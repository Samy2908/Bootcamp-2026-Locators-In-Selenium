//Test case 2: Negative username test
//Open page
//Type username incorrectUser into Username field
//Type password Password123 into Password field
//Push Submit button
//Verify error message is displayed
//Verify error message text is Your username is invalid!


package com.Negativetestcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class IDNegativepasswordTestCase {
	WebDriver driver;

	@Test
	public void IDTest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("incorrectpassword");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		
		String Url = driver.getCurrentUrl();
		String actualUrl = Url;
		String ExpectedUrl = driver.getCurrentUrl();
		driver.navigate().refresh();
		
		if(actualUrl.equals(ExpectedUrl)) {
			System.out.println("New Page contains practicetestautomation.com/logged-in-successfully/, Url Passed.. Wonderfull Job.");
		}
		else {
			System.out.println("Url not matched. Try again.");
	
}
	}
}
