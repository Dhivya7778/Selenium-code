package Day7;


import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait_1 {
public static void main(String[] args) throws InterruptedException
{
WebDriver wb=new EdgeDriver();
WebDriverWait mywait=new WebDriverWait(wb, Duration.ofSeconds(50));

wb.get("https://www.google.com/");
wb.manage().window().maximize();
Thread.sleep(5000);
wb.findElement(By.linkText("Gmail")).click();
wb.findElement(By.partialLinkText("Sign in")).click();
try {
WebElement y= mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label=\"Email or phone\"]")));
y.sendKeys("Dhivya@gmail.com");
}
catch(Exception e)
{
	e.printStackTrace();
	
}

}
}
