package Day9;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Promptalert {
	public static void main(String[] args)
	{
     WebDriver f=new ChromeDriver();
     f.get("https://testautomationpractice.blogspot.com/");
     f.manage().window().maximize();
     f.findElement(By.xpath("//button[text()='Prompt Alert']")).click();
     Alert promptalert=f.switchTo().alert();
     String s2= promptalert.getText();
     System.out.println(s2);
     /*promptalert.dismiss();
     boolean b2=f.findElement(By.xpath("//p[text()='User cancelled the prompt.']")).isDisplayed();
     System.out.println(b2);
    */
     promptalert.sendKeys("Bhavana");
     promptalert.accept();
     
     f.close();
     
	}

}
