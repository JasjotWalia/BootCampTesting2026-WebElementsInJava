package com.Coforge.WebElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WebElementsDemo {
	WebDriver driver;
	
	@Test
	public void ID_Test() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mybookings.easemytrip.com/");
		
		WebElement username=driver.findElement(By.id("txtEmailNew"));
		WebElement password=driver.findElement(By.id("txtEmail2"));
		System.out.println(username.isDisplayed());
		System.out.println(username.isEnabled());
		System.out.println(username.isSelected());
		System.out.println(username.getTagName());
		
		username.sendKeys("jasjotwalia1234@gmail.com");
		driver.findElement(By.xpath("//input[@id='shwotp']")).click();
		
		System.out.println("==================================");
		
		System.out.println(password.isDisplayed());
		System.out.println(password.isEnabled());
		System.out.println(password.isSelected());
		System.out.println(password.getTagName());
		password.sendKeys("example#1234");
		driver.findElement(By.xpath("//input[@ng-click='PasswordLogin()']")).click();
	}
}
