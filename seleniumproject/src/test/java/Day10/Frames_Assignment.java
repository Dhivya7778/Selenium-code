package Day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames_Assignment {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		WebElement frame5=driver.findElement(By.xpath("//frame[@src=\"frame_5.html\"]"));
		driver.switchTo().frame(frame5);
		driver.findElement(By.xpath("//input[@name=\"mytext5\"]")).sendKeys("links");
		driver.findElement(By.linkText("https://a9t9.com")).click();
		/*
		WebElement iframe1=driver.findElement(By.xpath("//div[@id='header']"));
		driver.switchTo().frame(iframe1);
		boolean b=driver.findElement(By.xpath("//img[@src=\"/Content/Images/ui.vision.logo2.webp\" and @class=\"responsive-img\"]")).isDisplayed();
		System.out.println(b);
		*/
		
	}

}
