package com.truverify.util;

import java.io.InputStream;
import java.util.Properties;

public class ConfigUtil {

    private static Properties properties = new Properties();

    static {

        try {

            InputStream input =
                    ConfigUtil.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            properties.load(input);

            System.out.println("Config Loaded Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}