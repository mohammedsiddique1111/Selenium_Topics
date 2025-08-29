package Test;
import java.io.FileReader;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.LoginClass;

public class RunLoginClass {
	   static WebDriver wd = null;
		public static void orangeHRM() throws Exception {
			wd = new ChromeDriver();
			wd.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			LoginClass l = new LoginClass(wd);
			Thread.sleep(3000);
			l.enterUN("admin");
			l.enterPW("admin123");
			l.loginClick();
			
			   FileReader fr = new FileReader("C:\\Users\\siddique.c\\eclipse-workspace\\Selenium\\MavenFramework\\OrangeHRM");
			  Properties p = new Properties();
			  p.load(fr);
//			  WebDriver wd = new ChromeDriver();
			  wd.get(p.getProperty("url"));
			  Thread.sleep(4000);
//			  driver.get(p.getProperty("Un"));
//			  driver.get(p.getProperty("pwd"));
//			  l.enterUN(p.getProperty("url"));
			  l.enterUN(p.getProperty("Un"));
			  l.enterPW(p.getProperty("pwd"));
			  l.loginClick();
	 
			  
		}
	 
		public static void main(String[] args) throws Exception {
			orangeHRM();
		}

}
