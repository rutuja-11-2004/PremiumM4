package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {

	public static String fromProperties(String key) throws IOException {
		//create object for properties
		
				Properties  prop= new Properties();
				//create stream between  properties and java file
				FileInputStream file=new  FileInputStream("./src/main/resources/Configuration.properties");
				//load stream inside the properties file
				prop.load(file);
		       return prop.getProperty(key);
		
	}

	
	
}