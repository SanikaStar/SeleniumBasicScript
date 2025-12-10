package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyOnWebElement {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		WebElement excellent=driver.findElement(By.id("pollanswers-1"));
//		System.out.println(excellent.isEnabled());
		if(excellent.isEnabled())
		{
			System.out.println("Excellent radio button is enabled");
			excellent.click();
			System.out.println("Pass");
		}else {
			driver.close();
			throw new Exception("Excellent radio button is not enabled and testScript fail");
		}
		driver.close();
	
	}

}
