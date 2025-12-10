package Basic;

import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyByTitle {
	public static void main(String[] args) throws Exception {
		String expected_title="Demo Web Shop/";
		
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com");
		
		
		String actual_title=driver.getTitle();
		System.out.println("Actual Title is"+actual_title);
		
		if(expected_title.equals(actual_title))
		{
			System.out.println("I am in targed page");
			System.out.println("I am ready to action");
		}
		else {
			System.out.println("I am not in targed page");
			driver.close();
			throw new Exception("I am finding defect");
		}
		driver.close();
	}

}
