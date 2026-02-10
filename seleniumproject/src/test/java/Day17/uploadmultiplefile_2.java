package Day17;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class uploadmultiplefile_2 {
	public static void main(String[] args)
	{
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		String s1="C:\\Users\\Dhivya\\Desktop\\Selenium.txt";
		String s2="C:\\Users\\Dhivya\\Desktop\\AWS.txt";
		driver.findElement(By.xpath("//input[@name=\"filesToUpload\"]")).sendKeys(s1+"\n"+s2);
		
		List<WebElement> count=driver.findElements(By.xpath("//ul[@id=\"fileList\"]/li"));
		
		//validation 1: no. of files uploaded
		int no=count.size();
		System.out.println(no);

		if (no==2)
		{
			System.out.println("number of file uploaded successfully");
		}
		else
		{
			System.out.println("number of files uploaded not matched");
		}
		
	
		
	}

}
