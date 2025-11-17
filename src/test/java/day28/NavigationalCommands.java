package day28;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		// driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		// taking url as an object
//		URL myurl = new URL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//
//		driver.navigate().to(myurl);

		
		// 2. navigate().back
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());
		
		//3.navigate().forward
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());
		
		//4. navigate().refresh
		driver.navigate().refresh();
		
		
	}

}
