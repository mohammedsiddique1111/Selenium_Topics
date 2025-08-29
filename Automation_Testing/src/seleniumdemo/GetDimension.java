package seleniumdemo;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetDimension {

	public static void main(String args[]) {
		WebDriver d = new ChromeDriver();
		Dimension d1 = new Dimension(500,700);
		d.manage().window().setSize(d1);
	}
}
