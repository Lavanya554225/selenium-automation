package com.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class webelementjavascriptexecutor {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            // Login
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");

            driver.findElement(By.id("login-button"))
                    .click();

            System.out.println("Login successful");

            // Locate an element
            WebElement element =
                    driver.findElement(By.id("inventory_container"));

            // Initialize JavascriptExecutor
            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            // Highlight element with red border
            js.executeScript(
                    "arguments[0].style.border='3px solid red';",
                    element
            );

            System.out.println("Element highlighted successfully");

            Thread.sleep(3000);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }
}
