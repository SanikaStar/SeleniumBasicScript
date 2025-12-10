package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class SelectDropDown {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("file:///C:/Users/sanik/Downloads/demo.html");
		
		Thread.sleep(2000);
		WebElement singleSelect=driver.findElement(By.id("standard_cars"));
		Select sel=new Select(singleSelect);
		sel.selectByIndex(2);
		Thread.sleep(1000);
		
		sel.selectByVisibleText("Land Rover");
		Thread.sleep(1000);
		
		sel.selectByValue("aud");
//		Thread.sleep(1000);
		driver.close();
	}

}
