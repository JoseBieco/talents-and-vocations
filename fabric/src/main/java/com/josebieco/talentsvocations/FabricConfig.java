package com.josebieco.talentsvocations;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.function.Supplier;

/**
 * Config do Fabric: {@code config/talentsvocations.properties}, uma chave por campo de {@link Config}
 * (COST_LEVELS vira costLevels, como no Forge). Chaves ausentes são escritas com o padrão.
 * shortcut: sem faixas nem comentários como no ForgeConfigSpec; valor fora do tipo cai no padrão.
 */
final class FabricConfig {

    private FabricConfig() {}

    static void load() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve(TalentsVocations.MODID + ".properties");
        Properties props = new Properties();
        if (Files.exists(file)) {
            try (Reader in = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                props.load(in);
            } catch (IOException e) {
                TalentsVocations.LOGGER.warn("Não foi possível ler {}; usando os padrões", file, e);
            }
        }
        boolean changed = false;
        for (Field field : Config.class.getFields()) {
            if (!Modifier.isStatic(field.getModifiers()) || field.getType() != Supplier.class) continue;
            try {
                Object def = ((Supplier<?>) field.get(null)).get();
                String key = key(field.getName());
                String raw = props.getProperty(key);
                if (raw == null) {
                    props.setProperty(key, String.valueOf(def));
                    changed = true;
                    continue;
                }
                Object value = parse(raw.trim(), def);
                field.set(null, (Supplier<Object>) () -> value);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException(e);
            }
        }
        if (changed) {
            try (Writer out = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
                props.store(out, "Talents & Vocations");
            } catch (IOException e) {
                TalentsVocations.LOGGER.warn("Não foi possível escrever {}", file, e);
            }
        }
    }

    /** COST_LEVELS -> costLevels */
    static String key(String constant) {
        StringBuilder sb = new StringBuilder();
        for (String part : constant.toLowerCase().split("_")) {
            sb.append(sb.isEmpty() ? part : Character.toUpperCase(part.charAt(0)) + part.substring(1));
        }
        return sb.toString();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    static Object parse(String raw, Object def) {
        try {
            if (def instanceof Integer) return Integer.parseInt(raw);
            if (def instanceof Double) return Double.parseDouble(raw);
            if (def instanceof Boolean) return Boolean.parseBoolean(raw);
            if (def instanceof Enum<?> e) return Enum.valueOf((Class) e.getDeclaringClass(), raw.toUpperCase());
        } catch (IllegalArgumentException e) {
            TalentsVocations.LOGGER.warn("Valor inválido '{}' na config; usando {}", raw, def);
        }
        return def;
    }
}
