package seleniumdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     WebDriver d = new ChromeDriver();
     d.get("https://www.Google.com");
     d.navigate().to("https://www.selenium.dev/downloads/");
     Thread.sleep(10000);
     d.navigate().back();
     d.navigate().forward();
     d.navigate().refresh();
     System.out.println(d.manage().window().getSize());
	}

}
