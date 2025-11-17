package iEngage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LaunchingIEngagePortal {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		
		driver.get("https://iengage.coforge.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("#ad-Credentials")).click();
		
		// username 
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("aquil.rafi@coforge.com");
		
		//pswd
		
		WebElement pswdField=driver.findElement(By.xpath("//input[@name='passwd']"));
		wait.until(ExpectedConditions.visibilityOf(pswdField));
		pswdField.sendKeys("Zaya@7761952241");
		
		//click on SignIn btn
		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		// verifying prompt is appearing or not
		
		WebElement ActionPrompt=driver.findElement(By.xpath("//h4[@Title='Action']"));
		
		wait.until(ExpectedConditions.visibilityOf(ActionPrompt));
		driver.quit();

	}

}
