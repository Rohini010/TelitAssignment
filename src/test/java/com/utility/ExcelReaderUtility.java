package com.utility;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.ui.pojo.User;

public class ExcelReaderUtility {
	public static Iterator<User> readExcelFile(String fileName) {
		
		File file=new File(System.getProperty("user.dir")+"//testData//loginData.xlsx");
		XSSFWorkbook xssfWorkbook;
		XSSFSheet xssfSheet;
		Iterator<Row> rowIterator;
		Row row;
		
		Cell emailAddressCell;
		Cell passwordCell;
		
		List<User> userList=new ArrayList<User>();
		User userData;
		try {
			 xssfWorkbook=new XSSFWorkbook(file);
		 xssfSheet=	 xssfWorkbook.getSheet("loginSheet");
rowIterator=	xssfSheet.iterator();
	rowIterator.next();
	while(rowIterator.hasNext()) {
		 row=rowIterator.next();
		emailAddressCell=row.getCell(0);
		passwordCell=row.getCell(1);
		System.out.println(emailAddressCell.toString() +" :  "+passwordCell.toString());
		userData=new User(emailAddressCell.toString(),passwordCell.toString());
		userList.add(userData);
		xssfWorkbook.close();
	}
		} catch (InvalidFormatException | IOException e) {
			e.printStackTrace();
		}
		
		return userList.iterator();
	}
}
