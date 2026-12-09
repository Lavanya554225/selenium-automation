package com.qa.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SynchronizationPractice {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();

            driver.get("https://www.saucedemo.com/");

            WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

            // Wait for username field
           // WebElement username = wait.until(
           //     ExpectedConditions.visibilityOfElementLocated(

                   // By.id("user-name")
               
            //);
                
            WebElement username =
            	    driver.findElement(By.id("user-name"));

            username.sendKeys("standard_user");

            // Enter password
            driver.findElement(By.id("password"))
                  .sendKeys("secret_sauce");

            // Click login
            driver.findElement(By.id("login-button")).click();

            // Wait for inventory page
            wait.until(
                ExpectedConditions.urlContains("inventory.html")
            );

            System.out.println("Login successful!");

            // Verify products page
            WebElement products = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.className("inventory_list")
                )
            );

            if (products.isDisplayed()) {
                System.out.println("Products page displayed successfully!");
            }

        } catch (Exception e) {

            System.out.println("Test failed: " + e.getMessage());

        } finally {

            driver.quit();
        }
    }
}
