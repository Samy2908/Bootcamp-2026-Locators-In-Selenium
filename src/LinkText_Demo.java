//count no.of links present in vitamins and suplements and print them in seqeunce order and also count number of links present in the vitamins and supliments.

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LinkText_Demo {
int Total= 0;
@Test
public void findElementById() throws Exception {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://www.hollandandbarrett.com/");
	Thread.sleep(5000);
	driver.findElement(By.xpath("//*[@id=\"onetrust-accept-btn-handler\"]")).click();
	driver.findElement(By.linkText("Vitamins & Supplements")).click();
	
	List<WebElement> links = driver.findElements(By.xpath("//a"));
	int linkCount = links.size();
	Total = Total + links.size();
	System.out.println("Number of Links:" + linkCount);
	
	for(int i= 1; i<links.size(); i++) {
		System.out.println(links.get(i).getText());
	}
}
}
