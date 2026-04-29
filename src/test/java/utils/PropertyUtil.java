package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtil {


private static final String FILE_PATH =
            "src/test/resources/config.properties";

    public static synchronized void updateProperty(String key, String value) {
        try {
            Properties props = new Properties();

            FileInputStream fis = new FileInputStream(FILE_PATH);
            props.load(fis);
            fis.close();

            props.setProperty(key, value);

            FileOutputStream fos = new FileOutputStream(FILE_PATH);
            props.store(fos, "Updated during execution");
            fos.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
