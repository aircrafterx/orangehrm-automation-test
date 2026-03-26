package com.Tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
		public WebDriver getDriver() {
			return driver.get();
		}

		@BeforeMethod
		public void setup() {
			WebDriver localDriver = new ChromeDriver();
			localDriver.manage().window().maximize();
			localDriver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
			localDriver.get("https://opensource-demo.orangehrmlive.com/");

			driver.set(localDriver);
		}

		@AfterMethod
		public void close() {
			getDriver().quit();
		}
}