package com.ui.dataProvider;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.google.gson.Gson;
import com.ui.pojo.User;
import com.ui.pojo.UserData;
import com.utility.CSVReaderUtility;
import com.utility.ExcelReaderUtility;

public class LoginDataProvider {
	
	
	@DataProvider(name ="LoginJsonDataProvider")
	public Iterator<Object[]> loginJsonDataProvider() throws FileNotFoundException {
		File filePath=new File(System.getProperty("user.dir")+"\\testData\\loginData.json");
		FileReader fileReader=new FileReader(filePath);
		Gson gson=new Gson();
UserData userData=gson.fromJson(fileReader, UserData.class);
List<Object[]> dataToReturn= new ArrayList<Object[]>();

for(User user: userData.getData())
{
	System.out.println(user);
	dataToReturn.add(new Object[] { user});	
}
		return dataToReturn.iterator();
		
	}
	
	@DataProvider(name="LoginCSVDataProvider")
	public Iterator<User> loginCSVDataProvider() {
	return	CSVReaderUtility.readCSVfile("loginData");
		
	}
	
	
	@DataProvider(name="loginExcelDataProvider")
	public Iterator<User> loginExcelDataProvider() {
		return ExcelReaderUtility.readExcelFile("loginData");
	}

}
