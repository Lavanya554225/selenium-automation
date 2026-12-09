package com.qa.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SynchronizationFailure {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Step 1: Open SauceDemo
            driver.get("https://www.saucedemo.com/");
            System.out.println("SauceDemo opened");

            // Step 2: Create explicit wait
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            // Step 3: Wait until login button is visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("login-button")));

            // Step 4: Access JavaScript executor
            JavascriptExecutor js = (JavascriptExecutor) driver;

            // Step 5: Create a temporary overlay
            js.executeScript(
                    "var overlay = document.createElement('div');" +
                    "overlay.id = 'test-overlay';" +
                    "overlay.style.position = 'fixed';" +
                    "overlay.style.top = '0';" +
                    "overlay.style.left = '0';" +
                    "overlay.style.width = '100%';" +
                    "overlay.style.height = '100%';" +
                    "overlay.style.background = 'rgba(0,0,0,0.1)';" +
                    "overlay.style.zIndex = '99999';" +
                    "document.body.appendChild(overlay);"
            );

            System.out.println("Temporary overlay created");

            // Step 6: Try clicking the login button
            // This should reproduce ElementClickInterceptedException
            try {
                driver.findElement(By.id("login-button")).click();

            } catch (Exception e) {
                System.out.println("Expected failure: "
                        + e.getClass().getSimpleName());
            }

            // Step 7: Remove the temporary overlay
            js.executeScript(
                    "document.getElementById('test-overlay').remove();"
            );

            System.out.println("Overlay removed");

            // Step 8: Wait until login button is clickable
            WebElement loginButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.id("login-button"))
            );

            // Step 9: Click the button successfully
            loginButton.click();

            System.out.println("Login button clicked successfully");

        } catch (Exception e) {

            System.out.println("Unexpected error: " + e.getMessage());

        } finally {

            // Step 10: Close browser
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}