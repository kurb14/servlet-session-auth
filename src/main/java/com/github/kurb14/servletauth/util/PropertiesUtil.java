package com.github.kurb14.servletauth.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.experimental.UtilityClass;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

@UtilityClass
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PropertiesUtil {
    private static final Properties PROPERTIES = new Properties();

    public static String get(String key){
        return PROPERTIES.getProperty(key);
    }

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try (InputStream inputStream = PropertiesUtil.class.getClassLoader().getResourceAsStream("application.properties")) {
            PROPERTIES.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
