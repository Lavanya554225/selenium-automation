package com.qa.tests;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript {

    public static void main(String[] args) {
 
        WebDriver driver = new ChromeDriver();

        try {

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Maximize browser
            driver.manage().window().maximize();

            // Login to SauceDemo
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");

            driver.findElement(By.id("login-button"))
                    .click();

            System.out.println("Login successful");

            // Locate inventory container
            WebElement element =
                    driver.findElement(By.id("inventory_container"));

            // Convert WebDriver to JavascriptExecutor
            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            // Scroll to the specific element
            js.executeScript(
                    "arguments[0].scrollIntoView(true);",
                    element
            );

            System.out.println("Scrolled to inventory container");

            Thread.sleep(2000);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            // Close browser
            driver.quit();
        }
    }
}