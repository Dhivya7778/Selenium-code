package Day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames_1 {
public static void main(String[] args)
{
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://ui.vision/demo/webtest/frames/");

//frame 1
WebElement frame1=driver.findElement(By.xpath("//frame[@src=\"frame_1.html\"]"));
driver.switchTo().frame(frame1); // switch to frame1
driver.findElement(By.xpath("//input[@name=\"mytext1\"]")).sendKeys("Sql");// giving input in frame 1
driver.switchTo().defaultContent(); //switch back to actual webpage

//frame 2
WebElement frame2=driver.findElement(By.xpath("//frame[@src=\"frame_2.html\"]"));
driver.switchTo().frame(frame2);
driver.findElement(By.xpath("//input[@name=\"mytext2\"]")).sendKeys("selenium");
driver.switchTo().defaultContent();

//frame 3
WebElement frame3=driver.findElement(By.xpath("//frame[@src=\"frame_3.html\"]"));
driver.switchTo().frame(frame3);
driver.findElement(By.xpath("//input[@name=\"mytext3\"]")).sendKeys("java");
driver.switchTo().frame(0);
driver.findElement(By.xpath("//div[@id=\"i12\"]//div[@class=\"AB7Lab Id5V1\"]")).click();
driver.findElement(By.xpath("//input[@aria-label=\"Other response\" and @class=\"Hvn9fb zHQkBf\"]")).sendKeys("Robot");
driver.switchTo().defaultContent();
}
}
