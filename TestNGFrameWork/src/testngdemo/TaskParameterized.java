package testngdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TaskParameterized {
	
	WebDriver wd;
	@Parameters({"firstname","secondname","address","email","phone"})
	@Test
	  public void loginDemo(String firstname,String secondname,String address,String email,String phone) throws InterruptedException {
		Thread.sleep(5000);
		WebElement fname = wd.findElement(By.xpath("//input[@placeholder='First Name']"));
		 fname.sendKeys(firstname);
		 WebElement sname = wd.findElement(By.xpath("//input[@placeholder='Last Name']"));
		 sname.sendKeys(secondname);
		 WebElement Address = wd.findElement(By.xpath("//textarea[@ng-model='Adress']"));
		 Address.sendKeys(address);
		 WebElement Email = wd.findElement(By.xpath("//input[@ng-model='EmailAdress']"));
		 Email.sendKeys(email);
		 WebElement Phonenumber = wd.findElement(By.xpath("//input[@ng-model='Phone']"));
		 Phonenumber.sendKeys(phone);
//		 WebElement Gender = wd.findElement(By.xpath("//input[@value='Male']"));
//		 fname.sendKeys(gender);
//		 
		 
	 }		
	
@BeforeTest
public void beforeTest() {
	  wd = new ChromeDriver();
	  wd.get("https://demo.automationtesting.in/Register.html");
	  wd.manage().window().maximize();
}
@AfterTest
public void afterTest() {
//wd.close();
}
}
