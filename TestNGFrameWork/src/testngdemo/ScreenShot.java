package testngdemo;

import org.testng.annotations.Test;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import com.google.common.io.Files;

public class ScreenShot {
  @Test
	public void login() throws InterruptedException, IOException {
		  WebDriver wd = new ChromeDriver();
		  wd.get("https://demoblaze.com/");
		  WebElement signup = wd.findElement(By.id("signin2"));
		  signup.click();
		  Thread.sleep(4000);
		  WebElement username = wd.findElement(By.id("sign-username"));
		  username.sendKeys("vijay");
		  Thread.sleep(4000);
		  WebElement password = wd.findElement(By.id("sign-password"));
		  password.sendKeys("viijay123");
		  Thread.sleep(4000);
		  WebElement signup_button = wd.findElement(By.xpath("//button[@type='button']"));
		  signup_button.click();
		  
		  File f = ((TakesScreenshot)wd).getScreenshotAs(OutputType.FILE);
		  Files.copy(f, new File("C:\\Users\\siddique.c\\Desktop\\screenshot\\p.jpeg"));//first argument is file name second argument is path
		  
		  System.out.println(signup_button.getText());
		  
	  }
	
	 
	  
}
  

