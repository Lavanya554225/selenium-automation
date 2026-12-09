package com.qa.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TimeoutExceptionDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            System.out.println("SauceDemo opened");

            // Enter valid credentials
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");

            // Click login
            driver.findElement(By.id("login-button"))
                    .click();

            System.out.println("Login button clicked");

            // Wait for an element that does not exist
            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(5));

            try {
                wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                        By.id("wrong-element")
                    )
                );

            } catch (Exception e) {
                System.out.println(
                    "Expected failure: " +
                    e.getClass().getSimpleName());
            }

            // Verify actual Products page
            WebElement productsTitle = driver.findElement(
                    By.className("title"));

            System.out.println(
                    "Actual page: " + productsTitle.getText());

        } finally {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}