package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import com.constants.Env;
import com.google.gson.Gson;
import com.ui.pojo.Config;
import com.ui.pojo.Environment;

public class JsonUtility {

	public static String readJson(Env env) {
		File filepath=new File(System.getProperty("user.dir")+"//config//config.json");
		FileReader fileReader = null;

		try {
			fileReader = new FileReader(filepath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Gson gson=new Gson();
		Config config=  gson.fromJson(fileReader, Config.class);
	Environment environment=	config.getEnvironments().get("QA");
	
		return environment.getUrl();

	}

}
