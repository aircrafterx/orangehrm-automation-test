package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class DashboardPage {

    WebDriver driver;

    By dashboardPageTitle = By.xpath("//h6[normalize-space()='Dashboard']");
    By options = By.xpath("//p[normalize-space()='Assign Leave']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyDashboardPageTitle() {
        String title = driver.findElement(dashboardPageTitle).getText();
        Assert.assertTrue(title.contains("Dashboard"));
    }

    public void verifyQuickLaunchOptions() {
        String optionText = driver.findElement(options).getText();
        Assert.assertTrue(optionText.contains("Assign Leave"));
    }
}
