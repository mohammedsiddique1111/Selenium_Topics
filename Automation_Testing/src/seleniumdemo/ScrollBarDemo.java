package seleniumdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollBarDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver d = new ChromeDriver();
		d.get("https://demo.automationtesting.in/Register.html");
		d.manage().window().maximize();
		WebElement submit = d.findElement(By.id("Button1"));
		JavascriptExecutor JE = (JavascriptExecutor)d;
		JE.executeScript("arguments[0]. ScrollIntoView();",submit);
//		JE.executeScript("scroll (0,450)");
	}

}
