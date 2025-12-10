package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StartUpScript {
	public static void main(String[] args) {
		//Create object for brower
		//here we upcasted to webDriver
		WebDriver driver=new ChromeDriver();
		//maximize the brower
		driver.manage().window().maximize();
		//go into website
		driver.get("https://demowebshop.tricentis.com/login");
		//close the webSite
		driver.close();
		
	}

}
