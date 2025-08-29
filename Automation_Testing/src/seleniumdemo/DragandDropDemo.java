package seleniumdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDropDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		WebDriver wd = new ChromeDriver();
//        wd.get("https://demo.automationtesting.in/Static.html");
//        wd.manage().window().maximize();
//        Actions actions = new Actions(wd);
//        WebElement drag = wd.findElement(By.id("angular"));
//        WebElement drag1 = wd.findElement(By.id("mango"));
//        WebElement drop = wd.findElement(By.id("droparea"));
//      
//
//        actions.dragAndDrop(drag, drop).build().perform();
//        actions.dragAndDrop(drag1, drop).build().perform();

		
		WebDriver wd = new ChromeDriver();
        wd.get("https://demo.guru99.com/test/drag_drop.html");
        wd.manage().window().maximize();
        
        Actions action = new Actions(wd);
        WebElement drag = wd.findElement(By.xpath("//a[text()='Bank]"));
        WebElement drop = wd.findElement(By.id("Bank"));
        WebElement drag2 = wd.findElement(By.id("amt8"));
        WebElement drop2 = wd.findElement(By.xpath("//a[text()='5000']"));
        action.dragAndDrop(drag, drop).build().perform();
        action.dragAndDrop(drag2, drop2).build().perform();
        
	}

}
