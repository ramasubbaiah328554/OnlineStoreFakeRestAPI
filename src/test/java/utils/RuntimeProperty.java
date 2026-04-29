package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class RuntimeProperty {
	

private static final String FILE_PATH =
            "src/test/resources/runtime.properties";

    private static Properties properties = new Properties();

    static {
        load();
    }

    private static void load() {
        try (FileInputStream fis = new FileInputStream(FILE_PATH)) {
            properties.load(fis);
        } catch (Exception e) {
            // ignore if file is empty/not yet created
        }
    }

    public static synchronized void set(String key, String value) {
        try (FileOutputStream fos = new FileOutputStream(FILE_PATH)) {
            properties.setProperty(key, value);
            properties.store(fos, "Updated at runtime");
        } catch (IOException e) {
            throw new RuntimeException("Unable to write runtime properties", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }

}
