package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import javax.management.RuntimeErrorException;

import groovyjarjarantlr4.v4.codegen.model.chunk.RulePropertyRef_text;

public class ConfigReader {
	
	Properties properties;
	private static final String CONFIG_FILE_PATH=".\\src\\test\\resources\\config.properties";
	
	public ConfigReader()
	{
		properties = new Properties();
		try(FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE_PATH)){
			properties.load(fileInputStream);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			throw new RuntimeException("Failed to load config.properties file");
		}
	}
	
	public String getProprty(String key)
	{
		return properties.getProperty(key);
	}
	public int getIntProprty(String key)
	{
		return Integer.parseInt(properties.getProperty(key));
	}
	

}
