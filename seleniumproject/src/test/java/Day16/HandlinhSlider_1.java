package Day16;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HandlinhSlider_1 {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		
		//Actions class
		Actions act=new Actions(driver);
		
		//minimum slider move towards right
		WebElement min_slider=driver.findElement(By.xpath("//span[@style=\"left: 0%;\"]"));
		System.out.println("Before sliding: "+ min_slider.getLocation());
		act.dragAndDropBy(min_slider, 100, 250).perform();
		System.out.println("After sliding: "+ min_slider.getLocation());
		
		//maximum slider move towards left
		WebElement max_slider=driver.findElement(By.xpath("//span[@style=\"left: 100%;\"]"));
		System.out.println("Before sliding: "+ max_slider.getLocation());
		act.dragAndDropBy(max_slider, -100, 250).perform();
		System.out.println("After sliding: "+ max_slider.getLocation());
		
		
		
		
		
		
	}

}
