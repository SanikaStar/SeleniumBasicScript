package Basic;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsMethod2 {
	public static void main(String[] args) throws InterruptedException {
		
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		List<WebElement> link = driver.findElements(By.xpath("//div[@class='header-links']/ul/li/a"));
		for (WebElement web : link) {
			web.click();
			Thread.sleep(1000);
			driver.navigate().back();
		}
		Thread.sleep(1000);
		driver.close();
	}
}
