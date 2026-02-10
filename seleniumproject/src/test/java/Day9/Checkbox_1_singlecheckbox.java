package Day9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkbox_1_singlecheckbox {
	public static void main(String[] args)
	{
		WebDriver a=new ChromeDriver();
		a.get("https://testautomationpractice.blogspot.com/");
		a.manage().window().maximize();
		a.findElement(By.xpath("//input[@class=\"form-check-input\" and @id=\"sunday\"]")).click();
		boolean enable=a.findElement(By.xpath("//input[@class=\"form-check-input\" and @id=\"sunday\"]")).isSelected();
		System.out.println(enable);
		a.close();
	}

}
