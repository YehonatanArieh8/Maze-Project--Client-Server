package Server;

import java.io.InputStream;
import java.util.Properties;

public class Configurations {
    private static final Properties props = new Properties();
    static {
        try {
            InputStream input = Configurations.class.getClassLoader().getResourceAsStream("config.properties");
            if (input != null) {
                props.load(input);
            } else {
                System.err.println("⚠️ קובץ config.properties לא נמצא!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static String get(String key) {
        return props.getProperty(key);
    }
}
