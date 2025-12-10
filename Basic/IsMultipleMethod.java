package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class IsMultipleMethod {
	
		public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.navigate().to("file:///C:/Users/sanik/Downloads/demo.html");
			
			Thread.sleep(2000);
			WebElement singleSelect=driver.findElement(By.id("standard_cars"));
			Select sel=new Select(singleSelect);
			sel.selectByIndex(2);
			Thread.sleep(1000);
//		sel.selectByVisibleText("BMW");
//		Thread.sleep(1000);
//		sel.selectByValue("for");
//		Thread.sleep(1000);
		
		if(sel.isMultiple())
		{
			System.out.println("It is multiple select dropdown menu...");
			sel.deselectByIndex(1);
			
		}else {
			System.out.println("It is single select dropdown menu");
			System.out.println("deselect can't be performed");
		}
		Thread.sleep(1000);
		driver.close();
		
	}

}
