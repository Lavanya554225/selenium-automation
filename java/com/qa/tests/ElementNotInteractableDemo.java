package com.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ElementNotInteractableDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            System.out.println("SauceDemo opened");

            // Locate username field
            WebElement username =
                driver.findElement(By.id("user-name"));

            // Hide the username field using JavaScript
            ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                    "arguments[0].style.display='none';",
                    username);

            System.out.println("Username field hidden");

            // Try interacting with the hidden field
            try {
                username.sendKeys("standard_user");
            } catch (Exception e) {
                System.out.println(
                    "Expected failure: " +
                    e.getClass().getSimpleName());
            }

            // Make the username field visible again
            ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                    "arguments[0].style.display='block';",
                    username);

            // Enter username successfully
            username.sendKeys("standard_user");

            System.out.println(
                "Username entered successfully");

        } finally {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
