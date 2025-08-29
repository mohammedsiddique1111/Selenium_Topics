package seleniumdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TabHandlingDemo {

	public static void main(String args[]) {
		 WebDriver wd = new FirefoxDriver();
		 String pw = wd.getWindowHandle();
		 wd.get("https://www.selenium.dev/downloads/");
		 wd.switchTo().newWindow(WindowType.TAB);
		 String cw = wd.getWindowHandle();
		 wd.get("https://www.google.com");
		 wd.switchTo().window(pw);
		 

	}
}
