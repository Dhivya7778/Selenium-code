package Day9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Authenticationpromptalert {
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver g=new ChromeDriver();
		g.get("http://admin:admin@the-internet.herokuapp.com/basic_auth");
		g.manage().window().maximize();
		
		g.close();
	}
}
