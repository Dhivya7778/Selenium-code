package Day1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

/*Test case
  ----------
 1) Launch Chrome browser.
 2) Open URL https://opencart.com/
 3) Validate title should be "OpenCart - Open Source Shopping Cart Solution"
 4) Close browser
 
 */
public class Firstprogram {

	public static void main(String[] args) {
		
		//1) Launch chrome browser.
		
		WebDriver driver=new ChromeDriver(); // (or) ChromeDriver driver=new ChromeDriver();
		
		//2) Open URL https://opencart.com/
		
		driver.get("https://opencart.com/");
		
		//3) Validate title should be "OpenCart - Open Source Shopping Cart Solution"
		
		String actual_title= driver.getTitle();
		
		
		if(actual_title.equals("OpenCart - Open Source Shopping Cart Solution"))
		{
			System.out.println("Test passed");
			
         }
		else
			
		{
			System.out.println("Test failed");
		}
		
		//4) Close browser
		 driver.close();

	}

}
