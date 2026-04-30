package Selenium.QA;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handles {

	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		WebElement searchBox=driver.findElement(By.name("q"));
		searchBox.sendKeys("iphone 15 pro max");
		searchBox.submit();
		String mainPage=driver.getWindowHandle();
		System.out.println("main page"+ mainPage);
		driver.findElement(By.className("RG5Slk")).click();
		
		Set<String> allPages=driver.getWindowHandles();
		
		for(String page:allPages)
			if(!page.equals(mainPage))
			{
				driver.switchTo().window(page);
				break;
			}
		System.out.println(driver.getCurrentUrl());
		
		List<WebElement> products= driver.findElements(By.xpath("//div[contains(.,'Store') or contains(.,'Superfast') or contains(.,'Camera') or contains(.,'Front Camera')]"));
		System.out.println(products.size());
		
		for(WebElement product:products)
		{
			System.out.println(product.getText());
		}
		
	}
}
