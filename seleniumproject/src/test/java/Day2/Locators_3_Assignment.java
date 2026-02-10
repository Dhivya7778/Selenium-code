package Day2;
/*
open application "https://www.demoblaze.com/index.html"
1)Total number of links
2) Total Number of images
3) Click on Any product link using linkText/partialLinkText 

 */


import org.openqa.selenium.edge.EdgeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Locators_3_Assignment {
	public static void main(String[] args)
	{
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.demoblaze.com/index.html");
		driver.manage().window().maximize();
		
		List<WebElement> num_link=driver.findElements(By.tagName("a"));
		System.out.println("Total number of links: "+ num_link.size());
		
		List<WebElement> num_img=driver.findElements(By.tagName("img"));
		System.out.println(num_img.size());
		
		driver.findElement(By.linkText("Contact")).click();
		
		
		
		
	}

}
