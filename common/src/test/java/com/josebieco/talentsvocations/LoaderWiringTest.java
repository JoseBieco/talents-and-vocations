package com.josebieco.talentsvocations;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Cada loader traduz os eventos dele para os eventos comuns de {@code ModEvents}. Um evento que um loader nunca dispara
 * desliga em silêncio os talentos que dependem dele, então todo {@code ModEvents.post(X)} precisa de um {@code new X(}
 * no código de cada loader (ou nos mixins compartilhados que aquele loader carrega).
 */
class LoaderWiringTest {

    static final Path ROOT = Path.of("..");
    static final Path COMMON_MIXINS = ROOT.resolve("common/src/main/java/com/josebieco/talentsvocations/mixin/bridge");

    /** Configs de mixin que cada loader carrega. O Forge não carrega a bridge: ele tem os eventos nativos. */
    static final Map<String, Set<String>> MIXIN_CONFIGS = Map.of(
            "forge", Set.of("talentsvocations.mixins.json"),
            "neoforge", Set.of("talentsvocations.mixins.json", "talentsvocations.bridge.mixins.json"),
            "fabric", Set.of("talentsvocations.mixins.json", "talentsvocations.bridge.mixins.json", "talentsvocations.fabric.mixins.json"));

    @Test
    void everyLoaderPostsEveryCommonEvent() throws IOException {
        String dispatcher = Files.readString(ROOT.resolve("common/src/main/java/com/josebieco/talentsvocations/event/ModEvents.java"));
        Set<String> events = new TreeSet<>();
        Matcher m = Pattern.compile("public static \\w+ post\\(([\\w.]+) event\\)").matcher(dispatcher);
        while (m.find()) events.add(m.group(1));
        assertTrue(events.size() > 30, "não achei as sobrecargas de ModEvents.post: " + events);

        List<String> missing = new ArrayList<>();
        for (String loader : MIXIN_CONFIGS.keySet()) {
            StringBuilder code = new StringBuilder(sources(ROOT.resolve(loader + "/src/main/java")));
            if (MIXIN_CONFIGS.get(loader).contains("talentsvocations.bridge.mixins.json")) code.append(sources(COMMON_MIXINS));
            for (String event : events) {
                if (!code.toString().contains("new " + event + "(")) missing.add(loader + ": " + event);
            }
        }
        assertTrue(missing.isEmpty(), "eventos comuns que o loader nunca dispara: " + missing);
    }

    @Test
    void loadersDeclareTheirMixinConfigs() throws IOException {
        Map<String, Path> manifests = Map.of(
                "forge", ROOT.resolve("forge/build.gradle"),
                "neoforge", ROOT.resolve("neoforge/src/main/resources/META-INF/neoforge.mods.toml"),
                "fabric", ROOT.resolve("fabric/src/main/resources/fabric.mod.json"));
        Pattern config = Pattern.compile("talentsvocations(\\.\\w+)?\\.mixins\\.json");
        for (var entry : manifests.entrySet()) {
            Set<String> declared = new TreeSet<>();
            Matcher m = config.matcher(Files.readString(entry.getValue()));
            while (m.find()) declared.add(m.group());
            assertEquals(new TreeSet<>(MIXIN_CONFIGS.get(entry.getKey())), declared, entry.getKey());
            for (String name : declared) {
                boolean exists = Files.exists(ROOT.resolve("common/src/main/resources/" + name))
                        || Files.exists(ROOT.resolve(entry.getKey() + "/src/main/resources/" + name));
                assertTrue(exists, entry.getKey() + " declara " + name + ", que não existe");
            }
        }
    }

    private static String sources(Path dir) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (Stream<Path> files = Files.walk(dir)) {
            for (Path p : files.filter(f -> f.toString().endsWith(".java")).toList()) sb.append(Files.readString(p, StandardCharsets.UTF_8));
        }
        return sb.toString();
    }
}
