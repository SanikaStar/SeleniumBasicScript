package Basic;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsMethod {
	public static void main(String[] args) throws InterruptedException {
		
	
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	List<WebElement> community_poll = driver.findElements(By.name("pollanswers-1"));
	for(WebElement web:community_poll)
	{
		web.click();
		Thread.sleep(1000);
	}
//	driver.close();
}
}