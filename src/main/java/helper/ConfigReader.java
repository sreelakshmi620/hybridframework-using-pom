package helper;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	public  static String getValue(String key) 
	{
		
		System.out.println("**** Getting value from config File "+key+" ****");
		
		String value=null;
		
		try {
			
		Properties pro= new Properties();
		
	   String path=System.getProperty("user.dir")+"/config/config.properties";
	   
		FileInputStream fis= new FileInputStream(path);
		
		pro.load(fis);
		
		 value=pro.getProperty(key);
		 System.out.println("key = " +key);
		 System.out.println("value = " +value);
		
	} 
	  catch(FileNotFoundException e) 
		{
			System.out.println("could not find the file"+e.getMessage());
		}
		catch(IOException e)
		{
			System.out.println("something went wrong while loading the file"+e.getMessage());
			
		}
		return value;
		
		
	
	}


}
