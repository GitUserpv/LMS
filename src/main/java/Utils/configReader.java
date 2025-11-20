package Utils;

import java.io.FileInputStream;
import java.util.Properties;

public class configReader {
	
	    private static Properties props;

	    static {
	        try {
	            FileInputStream fis = new FileInputStream(System.getProperty("user.dir") +"/src/test/resources/config.properties");
	            props = new Properties();
	            props.load(fis);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public static String get(String key) {
	        return props.getProperty(key);
	    }

}
