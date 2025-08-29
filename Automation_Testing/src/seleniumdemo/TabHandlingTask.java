package seleniumdemo;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
 
public class TabHandlingTask {
 
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver wd = new ChromeDriver();
		String first_window = wd.getWindowHandle();
		wd.get("https://changepond.com/");
		wd.switchTo().newWindow(WindowType.TAB);
 
		String second_window = wd.getWindowHandle();
		wd.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		wd.switchTo().window(first_window);
		
		Thread.sleep(2000);
		wd.switchTo().newWindow(WindowType.TAB);
		String third_window = wd.getWindowHandle();
		wd.get("https://ess.changepond.com/#/");
		wd.switchTo().window(first_window);
		Thread.sleep(2000);
		//1 to 2
		wd.switchTo().window(second_window);
		//2 to 3
		Thread.sleep(2000);
		wd.switchTo().window(third_window);
		//3 to 2
		Thread.sleep(2000);
		wd.switchTo().window(second_window);
		//2 to 1
		Thread.sleep(2000);
		wd.switchTo().window(first_window);
		//1 to 3
		Thread.sleep(2000);
		wd.switchTo().window(third_window);
		Thread.sleep(2000);
		wd.close();
		Thread.sleep(2000);
		wd.quit();
		
		
	}
 
}
 