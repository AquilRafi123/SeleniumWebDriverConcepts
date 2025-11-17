package day28;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();

		// this will open a new window
		driver.findElement(By.xpath("(//a[@target='_blank'])[5]")).click();
		Thread.sleep(5000);

		Set<String> windowIDs = driver.getWindowHandles();

		// Approach 1 : convert Set into List , so that we van use get method

//		List<String> windowList = new ArrayList(windowIDs);
//		String parentWinID=windowList.get(0);
//		String childWinID= windowList.get(1);
//		System.out.println("ParentWindowId: " +parentWinID );
//		System.out.println("ChildWindowId: " +childWinID );
//		
//		
//		// Switch to child WoindowId
//		driver.switchTo().window(childWinID);
//		System.out.println(driver.getTitle());
//		
//		// switch back to parent window ID 
//		driver.switchTo().window(parentWinID);
//		System.out.println(driver.getTitle());
//		

		// Approach 2 : when more than two browsers involved

		for (String windId : windowIDs) {
			String title = driver.switchTo().window(windId).getTitle();
			if (title.equals("OrangeHRM")) {
				System.out.println(driver.getCurrentUrl());
				// some validations on the Parent window Id
			}
		}

	}

}
