package testngdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Demo {
  @Test
  public void Login() throws InterruptedException {
//	 
	  WebDriver wd = new ChromeDriver();
	  wd.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  wd.manage().window().maximize();
	  Thread.sleep(4000);
	  System.out.println(wd.getTitle());
	  WebElement user = wd.findElement(By.name("username"));
	  user.sendKeys("Admin");
	  Thread.sleep(4000);
	  WebElement pass = wd.findElement(By.name("password"));
	  pass.sendKeys("admin123");
	  Thread.sleep(4000);
	  WebElement login = wd.findElement(By.xpath("//button[@type='submit']"));
	  login.click();
	  System.out.println(wd.getTitle());
	  wd.close();
	  
  }
}
