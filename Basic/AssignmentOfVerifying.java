package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentOfVerifying {
  public static void main(String[] args) throws InterruptedException {
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(1000);
	driver.findElement(By.partialLinkText("Digital")).click();
	Thread.sleep(1000);
	driver.findElement(By.linkText("3rd Album")).click();
	Thread.sleep(1000);
	
	driver.findElement(By.id("add-to-cart-button-53")).click();
	Thread.sleep(1000);
	
	driver.findElement(By.partialLinkText("Digital")).click();
	Thread.sleep(1000);
	driver.findElement(By.linkText("Music 2")).click();
	Thread.sleep(1000);
	driver.findElement(By.id("add-to-cart-button-51")).click();
	Thread.sleep(1000);
	
	//item3
	driver.findElement(By.partialLinkText("Digital")).click();
	Thread.sleep(1000);
	driver.findElement(By.xpath("/html/body/div[4]/div/div[4]/div[2]/div[2]/div[2]/div[3]/div/following-sibling::div[2]/div/div/following-sibling::div/h2/a")).click();
	Thread.sleep(1000);
	driver.findElement(By.id("add-to-cart-button-52")).click();
	Thread.sleep(1000);
	driver.findElement(By.className("cart-label")).click();
	Thread.sleep(1000);
	
	
	
	String beforeRemove=driver.findElement(By.className("cart-qty")).getText();
	driver.findElement(By.name("removefromcart")).click();
	Thread.sleep(1000);
	driver.findElement(By.name("updatecart")).click();
	Thread.sleep(3000);
	String AfterRemove=driver.findElement(By.className("cart-qty")).getText();
			
	if(beforeRemove.equals(AfterRemove))
	{
		System.out.println("Item is not removing");
	}
	else {
		System.out.println("item is remove");
	}
	
	
	driver.close();
}
}
