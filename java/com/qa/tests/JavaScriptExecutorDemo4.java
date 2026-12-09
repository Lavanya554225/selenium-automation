package com.qa.tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorDemo4 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            driver.manage().window().maximize();

            // Initialize JavascriptExecutor
            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            // Get page title using JavaScript
            String title = (String)
                    js.executeScript("return document.title;");

            // Print page title
            System.out.println("Page title: " + title);

            // Verify page title
            if (title.equals("Swag Labs")) {

                System.out.println("Page title verified successfully");

            } else {

                throw new AssertionError("Page title verification failed");
            }

            Thread.sleep(2000);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }
}