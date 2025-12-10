package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyTextField {
	public static void main(String[] args) throws Exception {
		String data="Selenium";
		ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://demowebshop.tricentis.com/");
        Thread.sleep(1000);
        WebElement searchField = driver.findElement(By.id("small-searchterms"));
        searchField.sendKeys(data);
        String currentData=searchField.getAttribute("value");
        if(data.equals(currentData))
        {
        	System.out.println("Both are same and test Cases pass");
        }else {
        	driver.close();
        	throw new Exception ("Both are not same and test case fail");
        }
        
        
        driver.close();
        
	}

}
