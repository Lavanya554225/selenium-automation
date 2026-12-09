package com.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorDemo3 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            // Initialize JavascriptExecutor
            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            // Enter username
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");

            // Enter password
            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");

            // Locate Login button
            WebElement loginButton =
                    driver.findElement(By.id("login-button"));

            // Click Login using JavaScriptExecutor
            js.executeScript(
                    "arguments[0].click();",
                    loginButton
            );

            System.out.println("Login button clicked using JavaScript");

            // Verify successful login
            if (driver.getCurrentUrl().contains("inventory.html")) {

                System.out.println("Login successful");

            } else {

                throw new AssertionError("Login failed");
            }

            Thread.sleep(2000);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }
}