package testngdemo;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;

public class AssignmentDataProvider {
  @Test(dataProvider = "dp")
  public void f(String n, String s) throws InterruptedException {
	  WebDriver wd = new ChromeDriver();
	  wd.get("https://testtrack.org/login-demo");
	  wd.manage().window().maximize();
	  Thread.sleep(4000);
	  WebElement username = wd.findElement(By.id("username"));
	  username.sendKeys(n);
	  WebElement password = wd.findElement(By.id("password"));
	  password.sendKeys(s);
	  WebElement loginbutton = wd.findElement(By.id("login-submit"));
	  loginbutton.click();
	  wd.close();
  }

  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { "testuser", "password123" },
      new Object[] { "Tester", "password" },
    };
  }
}
