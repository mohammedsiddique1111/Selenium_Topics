package testngdemo;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Git_TaskRegistration {
  @Test
  public void f() throws IOException, InterruptedException {
	  FileReader fr = new FileReader("C:\\Users\\siddique.c\\eclipse-workspace\\Selenium\\TestNGFrameWork\\src\\testngdemo\\data1.properties");
	  Properties p = new Properties();
	  p.load(fr);
	  WebDriver wd = new ChromeDriver();
	  wd.get(p.getProperty("url"));
	  System.out.println(wd.getTitle());
	  wd.manage().window().maximize();
	  
	  String Fw= wd.getWindowHandle();
	  wd.switchTo().newWindow(WindowType.TAB);
	  wd.get(p.getProperty("url1"));
	  wd.switchTo().window(Fw);
	  
	  WebElement fn = wd.findElement(By.id("username"));
	  Thread.sleep(3000);
	  fn.sendKeys(p.getProperty("fn"));
	  
	  WebElement email = wd.findElement(By.id("email"));
	  Thread.sleep(3000);
	  email.sendKeys(p.getProperty("email"));
	  
	  WebElement phone = wd.findElement(By.id("tel"));
	  Thread.sleep(3000);
	  phone.sendKeys(p.getProperty("phone"));
	  
	  JavascriptExecutor js = (JavascriptExecutor) wd;
	  js.executeScript("document.getElementById('fax').removeAttribute('disabled');");

	  
	  WebElement Faxno = wd.findElement(By.id("fax"));
	  Thread.sleep(3000);
	  Faxno.sendKeys(p.getProperty("Faxno"));
	  
	  
	  WebElement Uploadfile = wd.findElement(By.name("datafile"));
	  Thread.sleep(3000);
	  Uploadfile.sendKeys(p.getProperty("Uploadfile"));
	  
	  
	  WebElement Gender = wd.findElement(By.name("sgender"));
	  Select selectgender = new Select(Gender);
	  selectgender.selectByVisibleText("Male");
	  Thread.sleep(3000);
	  
	  WebElement Experience = wd.findElement(By.xpath("//input[@value='three']"));
	  Experience.click();
	  Thread.sleep(3000);
	  
	  WebElement Skills = wd.findElement(By.xpath("//input[@value='automationtesting']"));
	  Skills.click();
	  WebElement Skills2 = wd.findElement(By.xpath("//input[@value='manualtesting']"));
	  Skills2.click();
	  Thread.sleep(3000);
	  
	  WebElement Tools = wd.findElement(By.id("tools")); // or other locator for the select
	  Select selectTool = new Select(Tools);
	  selectTool.selectByVisibleText("Selenium");

	  Thread.sleep(3000);
	  
	  
	  WebElement submitbutton= wd.findElement(By.id("submit"));
	  submitbutton.click();
	  
	  
	  
	 

	  Thread.sleep(3000);
	  
	  
	 
	  
  }
}
