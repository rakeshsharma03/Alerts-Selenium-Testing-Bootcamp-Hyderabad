package com.AlertsDemo.Test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.Helper;

public class JavaScriptAlert {
	@Test
	public void TestPopups() throws Exception{
		WebDriver driver = Helper.startBrowser("Microsoft Edge");
		driver.get(null);
		
	}

}
