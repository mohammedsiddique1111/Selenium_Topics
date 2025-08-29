package seleniumdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Task {
 public static void main(String args[]) throws InterruptedException {
	 WebDriver wd = new FirefoxDriver();
	 WebDriver wd1 = new ChromeDriver();

	 wd.manage().window().maximize();
	 wd.get("https://www.selenium.dev/downloads/");
	 wd1.get("https://www.google.com");

//	 wd.manage().window().minimize();
//	 String title = wd.getTitle();
//	 System.out.println(title);
//	 if(title.equals("Welcome")) {
//		 System.out.println("Pass");
//	 }
//	 else {
//		 System.out.println("Fail");
//	 }
//	 System.out.println(wd.getCurrentUrl());
//	 Thread.sleep(10000);
//	 wd.close();
	 
 }
}
