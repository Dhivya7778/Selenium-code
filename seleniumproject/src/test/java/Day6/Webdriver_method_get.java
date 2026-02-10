package Day6;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webdriver_method_get {
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    
	    //get()
	    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(3000);

	    //getTitle()
	   String s=  driver.getTitle();
	   System.out.println(s);
	   
	   //getCurrentURL()
        String s1=driver.getCurrentUrl();
        System.out.println(s1);
        
        //getPageSource()
       // String s2= driver.getPageSource();
       // System.out.println(s2);
        
        //getWindowHandle()
        String s3=driver.getWindowHandle();
        System.out.println("Window ID is: "+s3);
        
        driver.findElement(By.linkText("OrangeHRM, Inc")).click(); 
        //getWindowHandles()
        Set<String> s4=driver.getWindowHandles();
        System.out.println(s4);
        
        driver.quit();
        
       
		
	}

}
