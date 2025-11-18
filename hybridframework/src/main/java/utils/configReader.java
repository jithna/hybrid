package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class configReader {
	static Properties prop;

    public static void loadConfig() {
        try {
            FileInputStream fis = new FileInputStream("src/config/config.properties");
            prop = new Properties();
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }
}
