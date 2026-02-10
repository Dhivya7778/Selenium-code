package Practice_1Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Locators_1_practice {
public static void main(String[] args) throws InterruptedException
{
WebDriver wd=new EdgeDriver();
wd.get("https://www.saucedemo.com/");
wd.manage().window().maximize();
//1)id
wd.findElement(By.id("user-name")).sendKeys("standard_user");
//7.4)cssSelector-tagname, classname, attribute
wd.findElement(By.cssSelector("input.input_error[placeholder='Password']")).sendKeys("secret_sauce");
//2)name
wd.findElement(By.name("login-button")).click();
//8.4)xpath with innerText or static visible text
boolean b1=wd.findElement(By.xpath("//span[text()='Products']")).isDisplayed();
System.out.println(b1);
//8.5)xpath with contains()
boolean b2=wd.findElement(By.xpath("//button[contains(@name, 'add-to-cart-sauce-labs-backpack')]")).isDisplayed();
System.out.println(b2);
//7.1)cssSelector-tagname, id
wd.findElement(By.cssSelector("button#add-to-cart-sauce-labs-backpack")).click();
Thread.sleep(5000);

wd.findElement(By.xpath("//*[@id=\"item_4_title_link\"]/div")).click();
//8.2)xpath with multiple attributes
wd.findElement(By.xpath("//*[@name=\"back-to-products\"][@data-test=\"back-to-products\"]")).click();
//5)Classname
wd.findElement(By.className("shopping_cart_link")).click();
//6)tagname
List<WebElement> l1=wd.findElements(By.tagName("button"));
System.out.println(l1);
//7.3)cssSelector with tagname, attribute
wd.findElement(By.cssSelector("button[data-test=\"continue-shopping\"]")).click();
//8.3.1)xpath with and operator
wd.findElement(By.xpath("//button[@data-test=\"add-to-cart-sauce-labs-onesie\" and @name=\"add-to-cart-sauce-labs-onesie\"]")).click();
//absoulte xpath
wd.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div/div/div[5]/div[2]/div[1]/a/div")).click();
//8.3.1)xpath with or operator
wd.findElement(By.xpath("//button[@name=\"back-to-products\" or @id=\"back-to-products\"]")).click();
//8.7)chained xpath
wd.findElement(By.xpath("//div[@id=\"shopping_cart_container\"]/a")).click();
Thread.sleep(5000);
//8.1)xpath using single attribute
wd.findElement(By.xpath("//*[@id='checkout']")).click();  
//7.2)cssSelector- tagname and class name
boolean b3=wd.findElement(By.cssSelector("span.title")).isDisplayed();
System.out.println(b3);

wd.findElement(By.xpath("//input[@placeholder=\"First Name\"]")).sendKeys("Dhivya");
wd.findElement(By.cssSelector("input#last-name")).sendKeys("Bharathi");
wd.findElement(By.name("postalCode")).sendKeys("560010");
wd.findElement(By.className("submit-button")).click();
wd.findElement(By.xpath("//button[@id=\"finish\"]")).click();
//8.6)xpath with starts-with()
wd.findElement(By.xpath("//button[starts-with(@id, 'back-to-products')]")).click();
wd.findElement(By.cssSelector("button#react-burger-menu-btn")).click();

Thread.sleep(5000);
//3)linkText
wd.findElement(By.linkText("All Items")).click();
//partialLinkText
wd.findElement(By.partialLinkText("Logou")).click();
String s=wd.getCurrentUrl();
if(s.equals("https://www.saucedemo.com/"))
{
	System.out.println("passed");
	}
else
{
	System.out.println("failed");
	}




}
}
