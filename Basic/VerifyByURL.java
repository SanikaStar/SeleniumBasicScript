package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByURL {
	public static void main(String[] args) throws InterruptedException {
		String expected_url="https://demowebshop.tricentis.com/";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		String actual_url=driver.getCurrentUrl();
		System.out.println("current url:"+actual_url);
		if(expected_url.equals(actual_url))
		{
			System.out.println("I am in my targed page");
			System.out.println("I am ready to do action");
			
		}
		else {
			System.out.println("I am not in targed page");
			System.out.println("I am finding the defect");
		}
		 driver.close();
	}
}
