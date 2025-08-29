package testngdemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TaskTestNG {
	WebDriver wd;
	  @Test(priority=2)
	  public void Validlogin() throws Exception {
		  Thread.sleep(2000);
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
	  @Test(priority=1)
	  public void INValidlogin() {
		  wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		  WebElement user = wd.findElement(By.name("username"));
		  user.sendKeys("admin");
		  wd.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		  WebElement pass = wd.findElement(By.name("password"));
		  pass.sendKeys("admin1234");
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
