package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DirectLocators {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver =new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
//		WebElement searchfield=driver.findElement(By.tagName("input"));
//		searchfield.sendKeys("PlayStation 5");
		
//		driver.findElement(By.tagName("a")).click();// can't use bcoz there is multiple a tag
//		driver.findElement(By.className("ico-register")).click();
		driver.findElement(By.className("button-1 search-box-button")).click(); // here it not work bcoz there is space in class name.it give invalid selector exception
		
		Thread.sleep(3000);
		driver.close();
		
	}

}
