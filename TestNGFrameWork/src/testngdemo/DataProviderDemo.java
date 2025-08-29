package testngdemo;

import org.testng.annotations.Test;

import javax.xml.datatype.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class DataProviderDemo {
  @Test(dataProvider = "dp")
  public void f(String n,String s) throws InterruptedException {
	  
	  WebDriver wd = new ChromeDriver();
	  wd.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  wd.manage().window().maximize();	 
	  Thread.sleep(4000);
	  WebElement username = wd.findElement(By.name("username"));
	  username.sendKeys(n);
	  WebElement password = wd.findElement(By.name("password"));
	  password.sendKeys(s);
	  WebElement loginbutton = wd.findElement(By.xpath("//button[@type='submit']"));
	  loginbutton.click();
	  
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "Admin", "admin123" },
      new Object[] { "admin", "admin12345" },
      new Object[] { "Admin", "admin1234" },
    };
  }
}
