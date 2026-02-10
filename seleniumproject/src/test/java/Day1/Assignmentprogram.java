package Day1;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebDriver;

/*Test case
----------
1) Launch edge browser.
2) Open URL https://demo.nopcommerce.com/
3) Validate title should be "nopCommerce demo store. Home page title"
4) Close browser
*/

public class Assignmentprogram {

	public static void main(String[] args)
	{
		//1) Launch edge browser.

		WebDriver driver= new EdgeDriver();
		
		//2) Open URL https://demo.nopcommerce.com/
		
		driver.get("https://demo.nopcommerce.com/");
		
		//3) Validate title should be "nopCommerce demo store. Home page title"
		String Actual_title = driver.getTitle();
		
				if(Actual_title.equals("nopCommerce demo store. Home page title"))
				{
					System.out.println("Passed");
				}
				else
				{
					System.out.println("Failed");
				}
		
				// 4) Close browser
				driver.close();
		 

	}
}
