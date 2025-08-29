package testngdemo;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ReadDataFromProperties {
  @Test
  public void f() throws Exception {
	  FileReader fr = new FileReader("C:\\Users\\siddique.c\\eclipse-workspace\\Selenium\\TestNGFrameWork\\src\\testngdemo\\data.properties");
	  Properties p = new Properties();
	  p.load(fr);
	  WebDriver wd = new ChromeDriver();
	  wd.get(p.getProperty("url"));
  }
}
