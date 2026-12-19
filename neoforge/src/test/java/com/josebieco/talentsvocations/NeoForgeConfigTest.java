package com.josebieco.talentsvocations;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** A config do NeoForge é uma cópia da do Forge com outra classe de spec: chaves, padrões, faixas e comentários iguais. */
class NeoForgeConfigTest {

    static final Pattern ENTRY = Pattern.compile("\\.comment\\(\"([^\"]*)\"\\)\\s*\\.(define\\w*)\\(([^;]*)\\);");

    @Test
    void sameEntriesAsForge() throws IOException {
        List<String> forge = entries(Path.of("../forge/src/main/java/com/josebieco/talentsvocations/ForgeConfig.java"));
        List<String> neo = entries(Path.of("src/main/java/com/josebieco/talentsvocations/NeoForgeConfig.java"));
        assertTrue(forge.size() >= 15, "não achei as entradas da ForgeConfig: " + forge);
        assertEquals(forge, neo);
    }

    @Test
    void bindsEveryCommonValue() throws IOException {
        String neo = Files.readString(Path.of("src/main/java/com/josebieco/talentsvocations/NeoForgeConfig.java"));
        String common = Files.readString(Path.of("../common/src/main/java/com/josebieco/talentsvocations/Config.java"));
        Matcher m = Pattern.compile("public static Supplier<[^>]+> (\\w+)").matcher(common);
        while (m.find()) assertTrue(neo.contains("Config." + m.group(1) + " = " + m.group(1) + ";"), "bind() não liga " + m.group(1));
    }

    private static List<String> entries(Path file) throws IOException {
        List<String> out = new ArrayList<>();
        Matcher m = ENTRY.matcher(Files.readString(file));
        while (m.find()) out.add(m.group(1) + " | " + m.group(2) + "(" + m.group(3).replaceAll("\\s+", " ") + ")");
        return out;
    }
}
