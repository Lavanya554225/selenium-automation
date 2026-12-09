package com.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementexception {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.saucedemo.com/");

            driver.manage().window().maximize();

            System.out.println("SauceDemo opened");

            // Identify the username element
            WebElement username = driver.findElement(
                By.id("user-name"));

            // Refresh the page
            driver.navigate().refresh();

            System.out.println("Page refreshed");

            // Try using the old element reference
            try {
                username.sendKeys("standard_user");
            } catch (Exception e) {
                System.out.println(
                    "Expected failure: " +
                    e.getClass().getSimpleName());
            }

            // Locate the element again
            WebElement newUsername = driver.findElement(
                By.id("user-name"));

            newUsername.sendKeys("standard_user");

            System.out.println(
                "Username entered successfully");

        } finally {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
