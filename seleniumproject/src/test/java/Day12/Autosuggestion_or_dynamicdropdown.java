package Day12;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggestion_or_dynamicdropdown {
	public static void main(String[] args)
	{
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//textarea[@aria-label=\"Search\"]")).sendKeys("java");
		
		List<WebElement> list=driver.findElements(By.xpath("//ul[@role=\"listbox\"]//li[@class=\"sbct PZPZlf\"]//div[@class=\"wM6W7d\"]/span"));
		System.out.println(list.size());
		
		
		for(int i=0;i<list.size();i++)
		{
			String data=list.get(i).getText();
			System.out.println(data);
        
            if(data.equals("java download"))
            {
            	list.get(i).click();
            	break;
            }
         }
		
        
//driver.close();
 
}

}
