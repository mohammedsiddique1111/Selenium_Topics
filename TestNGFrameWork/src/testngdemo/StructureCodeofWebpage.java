package testngdemo;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class StructureCodeofWebpage {
	WebDriver wd;
  @Test
  public void login() {
	  wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
	  WebElement user = wd.findElement(By.name("username"));
	  user.sendKeys("Admin");
	  wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
	  WebElement pass = wd.findElement(By.name("password"));
	  pass.sendKeys("admin123");
	  wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));


	  WebElement login = wd.findElement(By.xpath("//button[@type='submit']"));
	  login.click();
	  System.out.println(wd.getTitle());
  }
  
  @BeforeTest
  public void browsersetupTest() {
	  wd = new ChromeDriver();
	  wd.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  wd.manage().window().maximize();
  }
  

  @AfterTest
  public void teardownTest() {
	  wd.close();
	  
  }

}
