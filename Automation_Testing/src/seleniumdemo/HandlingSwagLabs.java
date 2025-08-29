package seleniumdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSwagLabs {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver d = new ChromeDriver();
//		d.get("https://www.saucedemo.com/");
//		d.findElement(By.id("user-name")).sendKeys("standard_user");
//		d.findElement(By.id("password")).sendKeys("secret_sauce");
//		Thread.sleep(1000);
//		d.findElement(By.id("login-button")).click();
//		System.out.println(d.getTitle());
//		
		d.get("https://www.saucedemo.com/");
		d.findElement(By.id("idToken1")).sendKeys("siddique");
		d.findElement(By.id("idToken2")).sendKeys("123456");
		d.findElement(By.className("checkmark")).click();
		d.findElement(By.ByPartialLinkText)
		
	}

}
