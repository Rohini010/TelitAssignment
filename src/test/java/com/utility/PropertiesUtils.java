package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import com.constants.Env;

public class PropertiesUtils {

	public static String readProperty(Env env,String propertyName) {
		File filepath=new File(System.getProperty("user.dir")+"//config//"+env+".properties");
		FileReader fileReader;
		Properties properties=new Properties();
		try {
			fileReader = new FileReader(filepath);
			properties.load(fileReader);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		 catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String url=properties.getProperty(propertyName);
		return url.toUpperCase();

	}

}
