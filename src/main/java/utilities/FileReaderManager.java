package utilities;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileReaderManager {

    public static Properties properties;

    static{
        try{
            FileInputStream fis = new FileInputStream("src/main/resources/config/config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Configuration properties not found" + e);
        }
    }


    public static String getProperty(String key){
        return properties.getProperty(key);
    }
}
