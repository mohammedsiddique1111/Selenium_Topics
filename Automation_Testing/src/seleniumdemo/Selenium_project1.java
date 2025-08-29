package seleniumdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Selenium_project1 {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver wd = new ChromeDriver();//To Open ChromeBrowser
		//WebDriver wd1 = new FirefoxDriver();
		wd.get("https://www.selenium.dev/downloads/");// To Open Webpage
		wd.manage().window().maximize();
		//Thread.sleep(10000);
		//wd.manage().window().minimize();
		System.out.println(wd.getTitle());
		System.out.println(wd.getCurrentUrl());
		System.out.println(wd.getPageSource());
		wd.close();
	

	}

}
