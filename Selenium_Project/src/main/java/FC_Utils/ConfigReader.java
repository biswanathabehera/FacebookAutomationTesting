package FC_Utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    public static String getProperty(String key) {
        try {
            Properties prop = new Properties();
            FileInputStream fis = new FileInputStream("src/main/resources/FC_Resources/confi.properties");
            prop.load(fis);
            return prop.getProperty(key);
        } catch (Exception e) {
            return null;
        }
    }
}
