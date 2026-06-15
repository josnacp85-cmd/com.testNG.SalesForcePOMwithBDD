package com.automation.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {
	public static String readDataFromPropertiesFile(String path, String key) {
		File file = new File(path);
		FileInputStream fis=null;
		Properties prop = new Properties();
		String data=null;
		try {
			fis =new FileInputStream(file);
			prop.load(fis);
			data =prop.getProperty(key);
			fis.close();
		}
		catch(FileNotFoundException ex) {
			ex.printStackTrace();
		}
		catch(IOException io) {
			io.printStackTrace();
			
		}
		return data;
	}
	

}
