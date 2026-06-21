package com.AlertsDemo.Test;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.Helper;

public class DemoAlerts {
	@Test
	public void TestPopups() throws Exception{
		WebDriver driver = Helper.startBrowser("GC");
		driver.get("https://ksrtc.in/login");
		driver.findElement(By.name("proceed")).click();
		Thread.sleep(5000);
		
		Alert alert = driver.switchTo().alert();
		System.out.println(alert.getText());
		String text = alert.getText();
		
		if(text.equals("Please enter a valid Username "));
		
		
		
	}
	

}
