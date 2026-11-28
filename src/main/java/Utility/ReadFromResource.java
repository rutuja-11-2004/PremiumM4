package Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFromResource {
	public static String fromProperties(String key) throws IOException {
		
		Properties pop=new Properties();
		FileInputStream file=new  FileInputStream("./src/main/resources/configuration.properties");
//		//load stream inside the properties file
   		pop.load(file);
		return  pop.getProperty(key);
		
	}

}