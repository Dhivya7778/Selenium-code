package Day15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Draganddrop_4 {
	public static void main(String[] args)
	{
     WebDriver driver= new ChromeDriver();
     driver.get("https://testautomationpractice.blogspot.com/");
     driver.manage().window().maximize();
     WebElement drag=driver.findElement(By.xpath("//div[@id=\"draggable\"]"));
     WebElement drop=driver.findElement(By.xpath("//div[@id=\"droppable\"]"));
     
     Actions act=new Actions(driver);
     act.dragAndDrop(drag,drop).perform();
     
     WebElement validate=driver.findElement(By.xpath("//div[@id=\"droppable\"]/p[text()='Dropped!']"));
     String s1=validate.getText();
     System.out.println(s1);
     
     if(s1.equals("Dropped!"))
     {
    	 System.out.println("Testing passed");
    	 
     }
     else
     {
    	 System.out.println("Testing failed");
     }
     
     
	}

}
