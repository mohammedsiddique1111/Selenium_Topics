package seleniumdemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByClassName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoRegistration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver d = new ChromeDriver();
		d.get("https://demo.automationtesting.in/Register.html");
		d.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("Mohammed");
		d.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Siddique");
		d.findElement(By.xpath("//textarea[@ng-model='Adress']")).sendKeys("20A 1street Teachers Colony Khaderpet");
		d.findElement(By.xpath("//input[@ng-model='EmailAdress']")).sendKeys("Siddique@gmail.com");
		d.findElement(By.xpath("//input[@ng-model='Phone']")).sendKeys("7894561230");
		d.findElement(By.xpath("//input[@value='Male']")).click();

		d.findElement(By.id("checkbox1")).click();
		
		d.findElement(By.xpath("//div[@id='msdd']")).click();

		Select s = new Select(d.findElement(By.id("Skills")));
		s.selectByVisibleText("SQL");
	
		Select Y = new Select(d.findElement(By.id("yearbox")));
		Y.selectByValue("2003");
		
		Select M = new Select(d.findElement(By.xpath("//select[@ng-model='monthbox']")));
		M.selectByVisibleText("February");
		
		
		Select D = new Select(d.findElement(By.id("daybox")));
		D.selectByValue("19");
		
		d.findElement(By.xpath("//div[@id='msdd']")).click();
		d.findElement(By.xpath("//a[contains(text() , 'Hindi')]")).click();
		
		d.findElement(By.id("firstpassword")).sendKeys("siddique@123");
		d.findElement(By.id("secondpassword")).sendKeys("siddique@123");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		


	



		

		

	}

}
