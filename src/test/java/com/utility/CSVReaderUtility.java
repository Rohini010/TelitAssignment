package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.Assert;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import com.ui.pojo.User;

public class CSVReaderUtility {
	public static Iterator<User> readCSVfile(String fileName)  {
		
		File filepath=new File(System.getProperty("user.dir")+"//testData//"+fileName+".csv");
		
		Assert.assertTrue(filepath.getName().toLowerCase().endsWith(".csv"), "Invalid file format. Expected a CSV file.");
		FileReader fileReader=null;
		CSVReader csvReader;
		String[] line;
		List<User> userList = null;
		User userData;
	
		try {
			fileReader = new FileReader(filepath);
			 csvReader=new CSVReader(fileReader);
			 csvReader.readNext();
				userList=new ArrayList<User>();
			while((line=csvReader.readNext())!=null) {
				userData=new User(line[0], line[1]);
				userList.add(userData);
			}
			
		
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		catch (CsvValidationException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		return userList.iterator();

	}

}
