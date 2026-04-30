package Selenium.QA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC01 {

	public static void main(String[] args)
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		WebElement myDropdown=driver.findElement(By.xpath("//span[text()='My Account']"));
		myDropdown.click();
		WebElement anchor=driver.findElement(By.xpath("//a[@href='https://tutorialsninja.com/demo/index.php?route=account/register']"));
		anchor.click();
		WebElement name= driver.findElement(By.id("input-firstname"));
		name.sendKeys("Pavan");
		WebElement last= driver.findElement(By.id("input-lastname"));
		last.sendKeys("Alagam");
		WebElement email= driver.findElement(By.id("input-email"));
		email.sendKeys("pavan118@gmail.com");
		WebElement number= driver.findElement(By.id("input-telephone"));
		number.sendKeys("470-285-1669");
		WebElement pass= driver.findElement(By.id("input-password"));
		pass.sendKeys("pavan98765");
		WebElement pwd= driver.findElement(By.id("input-confirm"));
		pwd.sendKeys("pavan98765");
		WebElement btn= driver.findElement(By.xpath("//input[@type='checkbox']"));
		btn.click();
		WebElement button= driver.findElement(By.xpath("//input[@type='submit']"));
		button.click();
		WebElement link= driver.findElement(By.linkText("Continue"));
		link.click();
		
		WebElement h1= driver.findElement(By.xpath("//div[@id='content']/h1"));
		String actualp=h1.getText();
		String expectedp="Your Account Has Been Created!";
		
		if(actualp.equals(expectedp))
		{
			System.out.println("proper page heading is displayed");
		}
		else
		{
			System.out.println("proper page heading is not displayed");
		}
		
		WebElement foll= driver.findElement(By.xpath("//div[@id='content']/h1/following-sibling::p"));
		String actual=foll.getText();
		String expected="Congratulations! Your new account has been successfully created!";
		
		if(actual.equals(expected))
		{
			System.out.println("proper page heading is displayed");
		}
		else
		{
			System.out.println("proper page heading is not displayed");
		}
		
		WebElement line= driver.findElement(By.xpath("//div[@id='content']/h1/following-sibling::p[2]"));
		String actuall=line.getText();
		String expectedl="You can now take advantage of member privileges to enhance your online shopping experience with us.";
		if(actuall.equals(expectedl))
		{
			System.out.println("proper page heading is displayed");
		}
		else
		{
			System.out.println("proper page heading is not displayed");
		}
		
		WebElement para= driver.findElement(By.xpath("//div[@id='content']/h1/following-sibling::p[3]"));
		String paraActual=para.getText();
		String paraExpected="If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
		if(paraActual.equals(paraExpected))
		{
			System.out.println("proper page heading is displayed");
		}
		else
		{
			System.out.println("proper page heading is not displayed");
		}
		
		WebElement paraLast =driver.findElement(By.xpath("//div[@id='content']/h1/following-sibling::p[4]"));
		String actualLast=paraLast.getText();
		String expectedlast="A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please";
		if(actualLast.equals(expectedlast))
		{
			System.out.println("proper page heading is displayed");
		}
		else
		{
			System.out.println("proper page heading is not displayed");
		}
		
		WebElement con= driver.findElement(By.xpath("//a[text()='Continue']"));
		con.click();
		//WebElement account= driver.findElement(By.xpath("//span[text()='My Account']"));
		
		//account.click();
		
		//WebElement log=driver.findElement(By.linkText("Logout"));
		//log.click();
	}
}
