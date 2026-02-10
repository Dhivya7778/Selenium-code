package Day17;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class uploadsinglefile_1 {
	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();
		
		//upload single file
		driver.findElement(By.xpath("//input[@name=\"filesToUpload\"]")).sendKeys("C:\\Users\\Dhivya\\Desktop\\Selenium.txt");
		
		
		//validation
		WebElement ele=driver.findElement(By.xpath("//ul[@id=\"fileList\"]/li"));
		String s1=ele.getText();
		if(s1.equals("Selenium.txt"))
		{
			System.out.println("file uploaded successfully");
			
		}		
		else
		{
			System.out.println("file uploaded failed");
		}
	}

}
