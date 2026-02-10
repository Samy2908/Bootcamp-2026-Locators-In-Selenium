import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Locator_Case_Study_1 {

	WebDriver driver;

	@BeforeTest
	public void login() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

	@Test(priority = 1)
	public void Testpart() throws Exception {

		driver.get("https://www.easycalculation.com/");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Age Calculator")).click();

	}

	@Test(priority = 2)
	public void totalLinksAndImages() {

		List<WebElement> links = driver.findElements(By.tagName("a"));
		List<WebElement> images = driver.findElements(By.tagName("img"));
		
		int totalLinks = links.size();
		int totalImages = images.size();

		System.out.println("Total Links: " + totalLinks);
		System.out.println("Total Images: " + totalImages);
		
		System.out.println("First 10 Links:");
		
		for(int i = 0 ; i < 10; i++) {
			System.out.println(links.get(i).getText());
		}
		
		System.out.println("First 5 images: ");
		
		for(int i = 0 ; i < 5; i++) {
			System.out.println(images.get(i).getAttribute("src"));
		}
		
		

	}
	
	@Test(priority = 3) 
	public void enterDob() {
		driver.findElement(By.id("i21")).sendKeys("29");
		driver.findElement(By.id("i22")).sendKeys("8");
		driver.findElement(By.id("i23")).sendKeys("2003");
		
	}
	
	@Test(priority = 4)
	public void gobutton() {
		driver.findElement(By.name("but")).click();
	}
	
	
	@Test(priority = 5) 
		public void reset() throws Exception {
			Thread.sleep(3000);
			driver.findElement(By.xpath("//input[@value='Reset']")).click();
			
		}
	@Test(priority = 6) 
		public void printresult() {
			System.out.println("Your Age is: ");
		}
	
	
	

	@AfterTest
	public void Logout() throws Exception {
		
		Thread.sleep(2000);
		driver.quit();
	}
}
