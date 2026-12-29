package util;

import java.io.InputStream;
import java.util.Properties;

public class PropertyUtil {

    /**
     * Loads db.properties from the classpath.
     */
    public static Properties getProperties() {
        Properties props = new Properties();
        try (InputStream in = PropertyUtil.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (in == null) {
                throw new RuntimeException(
                    "db.properties not found on classpath. " +
                    "Make sure it is directly inside src/ (not inside a package).");
            }
            props.load(in);
            return props;

        } catch (Exception e) {
            throw new RuntimeException("Failed to read db.properties", e);
        }
    }

    /**
     * Returns the JDBC URL only — credentials are passed separately
     * so special characters in the password (#, @, etc.) are not URL-parsed.
     */
    public static String getPropertyString() {
        Properties props = getProperties();
        String host = props.getProperty("hostname");
        String port = props.getProperty("port");
        String db   = props.getProperty("dbname");

        return "jdbc:mysql://" + host + ":" + port + "/" + db
                + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    }
}