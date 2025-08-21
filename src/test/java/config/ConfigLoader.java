package config;



import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {
    private static final Properties props = new Properties();

    static {
        try (InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream("env.properties")) {
            if (is == null) throw new IllegalStateException("env.properties not found");
            props.load(is);
        } catch (Exception e) { throw new RuntimeException(e); }
    }

    public static String get(String key) {
        String val = System.getProperty(key, props.getProperty(key));
        if (val == null) throw new IllegalArgumentException("Missing config key: " + key);
        return val;
    }
}
