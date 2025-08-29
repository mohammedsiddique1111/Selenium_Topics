package testngdemo;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class ParameterExample {
	WebDriver wd;
//  @Test
//  @Parameters({"us","pwd"})
//  public void loginDemo(String us,String pwd) {
//	  WebElement username = wd.findElement(By.id("idToken1"));
//	  username.sendKeys(us);
//	  WebElement password = wd.findElement(By.id("idToken2"));
//	  password.sendKeys(pwd);
//	  WebElement login = wd.findElement(By.id("loginButton_0"));
//	  login.click();
//  }
//  @BeforeTest
//  public void beforeTest() {
//	  wd = new ChromeDriver();
//	  wd.get("https://accounts.saucelabs.com/am/XUI/#login/");
//	  wd.manage().window().maximize();
//  }
//
//  @AfterTest
//  public void afterTest() {
//	  wd.close();
//  }
	
	
	 @Test
	  @Parameters({"firstname","secondname","address","email","phone","gender"})
	  public void loginDemo(String firstname,String secondname,String address,String email,String phone,String gender) {
		 WebElement fname = wd.findElement(By.xpath("//input[@placeholder='FirstName']"));
		 fname.sendKeys(firstname);
		 WebElement sname = wd.findElement(By.xpath("//input[@placeholder='LastName']"));
		 fname.sendKeys(secondname);
		 WebElement Address = wd.findElement(By.xpath("//textarea[@ng-model='Adress']"));
		 fname.sendKeys(address);
		 WebElement Email = wd.findElement(By.xpath("//input[@ng-model='EmailAdress']"));
		 fname.sendKeys(email);
		 WebElement Phonenumber = wd.findElement(By.xpath("//input[@ng-model='Phone']"));
		 fname.sendKeys(phone);
		 WebElement Gender = wd.findElement(By.xpath("//input[@value='Male']"));
		 fname.sendKeys(gender);
		 
		 
	 }		
	
@BeforeTest
  public void beforeTest() {
	  wd = new ChromeDriver();
	  wd.get("https://demo.automationtesting.in/Register.html");
	  wd.manage().window().maximize();
  }
@AfterTest
public void afterTest() {
  wd.close();
}
	

}
