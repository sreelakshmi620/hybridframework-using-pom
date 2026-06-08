package testcases;

import helper.ConfigReader;

public class Sample 
{

	public static void main(String args[])
	{
		String value=ConfigReader.getValue("lambdahub");
		System.out.println(value);

	}
}
