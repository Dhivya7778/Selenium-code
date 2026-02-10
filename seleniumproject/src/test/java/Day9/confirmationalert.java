package Day9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class confirmationalert {
	public static void main(String[] args)
	{
		WebDriver e=new ChromeDriver();
		e.get("https://testautomationpractice.blogspot.com/");
		e.manage().window().maximize();
		e.findElement(By.xpath("//button[text()='Confirmation Alert']")).click();
		Alert confirmalert=e.switchTo().alert();
		String s1=confirmalert.getText();
		System.out.println(s1);
		//confirmalert.accept();
		//boolean b1=e.findElement(By.xpath("//p[text()='You pressed OK!']")).isDisplayed();
		confirmalert.dismiss();
		boolean b1=e.findElement(By.xpath("//p[text()='You pressed Cancel!']")).isDisplayed();
		System.out.println(b1);
		e.close();
		
	}

}
