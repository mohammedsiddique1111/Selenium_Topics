package testngdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ParallelExecution {
  @Test(groups= {"sanity"})
  public void chromebowser() throws InterruptedException {
	  WebDriver wd = new ChromeDriver();
	  wd.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  wd.manage().window().maximize();	 
	  Thread.sleep(4000);
	  WebElement username = wd.findElement(By.name("username"));
	  username.sendKeys("Admin");
	  WebElement password = wd.findElement(By.name("password"));
	  password.sendKeys("admin123");
	  WebElement loginbutton = wd.findElement(By.xpath("//button[@type='submit']"));
	  loginbutton.click();  
	  }


@Test(groups= {"smoke"})
public void edgebowser() throws InterruptedException {
	  WebDriver wd = new EdgeDriver();
	  wd.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  wd.manage().window().maximize();	 
	  Thread.sleep(4000);
	  WebElement username = wd.findElement(By.name("username"));
	  username.sendKeys("Admin");
	  WebElement password = wd.findElement(By.name("password"));
	  password.sendKeys("admin123");
	  WebElement loginbutton = wd.findElement(By.xpath("//button[@type='submit']"));
	  loginbutton.click(); 
	  }

@Test
public void firefoxbowser() throws InterruptedException {
	  WebDriver wd = new FirefoxDriver();
	  wd.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  wd.manage().window().maximize();	 
	  Thread.sleep(4000);
	  WebElement username = wd.findElement(By.name("username"));
	  username.sendKeys("Admin");
	  WebElement password = wd.findElement(By.name("password"));
	  password.sendKeys("admin123");
	  WebElement loginbutton = wd.findElement(By.xpath("//button[@type='submit']"));
	  loginbutton.click(); 
	  }
}
