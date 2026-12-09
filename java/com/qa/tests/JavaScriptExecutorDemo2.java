package com.qa.tests;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorDemo2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            // Initialize JavascriptExecutor
            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            // Locate username textbox
            WebElement username =
                    driver.findElement(By.id("user-name"));

            // Enter username using JavaScript
            js.executeScript(
                    "arguments[0].value='standard_user';",
                    username
            );

            System.out.println("Username entered using JavaScript");

            Thread.sleep(2000);

            // Enter password normally
            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");

            // Click login normally
            driver.findElement(By.id("login-button"))
                    .click();

            System.out.println("Login successful");

            Thread.sleep(2000);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }
}