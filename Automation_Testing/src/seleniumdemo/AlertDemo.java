package seleniumdemo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class AlertDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        WebDriver wd = new ChromeDriver();
        wd.get("https://demo.automationtesting.in/Alerts.html");
        wd.manage().window().maximize();
        WebElement button = wd.findElement(By.xpath("//button[@onclick='alertbox()']"));
        button.click();
        Thread.sleep(1000);
        
        WebElement b3 = wd.findElement(By.xpath("//button[@onclick()='confirmbox() ']"));
        b3.click();
        Alert al = wd.switchTo().alert();
       System.out.println(al.getText()); 
        al.accept();
        
        WebElement alert2 = wd.findElement(By.xpath("//a[text()='Alert with OK & Cancel  ']"));
        alert2.click();
        b3.click();
        Alert al1 = wd.switchTo().alert();
       System.out.println(al1.getText()); 
        al1.accept();
        }

}
