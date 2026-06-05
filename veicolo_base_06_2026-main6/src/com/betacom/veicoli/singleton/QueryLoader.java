package com.betacom.veicoli.singleton;

import java.io.InputStream;
import java.util.Properties;

public class QueryLoader {

    private static Properties props = new Properties();

    static {
        try (InputStream is = QueryLoader.class
                .getClassLoader()
                .getResourceAsStream("queries.properties")) {

            props.load(is);

        } catch (Exception e) {
            throw new RuntimeException("Errore caricamento queries.properties", e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }
}
