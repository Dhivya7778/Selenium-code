package Day12;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Assignment_autosuggestiondropdown {
	public static void main(String[] args)
	{
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//input[@class=\"wikipedia-search-input\"]")).sendKeys("Selenium");
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
		List<WebElement> list=driver.findElements(By.xpath("//div[@id=\"Wikipedia1_wikipedia-search-results\"]//a"));
		int count=list.size();
		System.out.println(count);
		
		for(int i=0; i<count; i++) {
			list.get(i).click();
		}
		
		
		
	}

}
