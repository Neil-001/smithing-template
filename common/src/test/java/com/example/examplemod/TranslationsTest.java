package com.example.examplemod;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.example.examplemod.core.Heading;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

class TranslationsTest {
    @Test
    void everyHeadingHasAName() throws IOException {
        try (InputStream in = ExampleMod.class.getResourceAsStream("/assets/examplemod/lang/en_us.json")) {
            JsonObject names = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8))
                    .getAsJsonObject();
            for (Heading heading : Heading.values()) assertTrue(names.has(heading.key()), heading.key());
        }
    }
}
