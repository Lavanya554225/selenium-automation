package com.qa.tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Scrollupdown {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Maximize browser
            driver.manage().window().maximize();

            // Login
            driver.findElement(
                    org.openqa.selenium.By.id("user-name"))
                    .sendKeys("standard_user");

            driver.findElement(
                    org.openqa.selenium.By.id("password"))
                    .sendKeys("secret_sauce");

            driver.findElement(
                    org.openqa.selenium.By.id("login-button"))
                    .click();

            System.out.println("Login successful");

            // Convert WebDriver to JavascriptExecutor
            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            // Scroll down by 500 pixels
            js.executeScript("window.scrollBy(0, 500);");

            System.out.println("Scrolled down by 500 pixels");

            Thread.sleep(2000);

            // Scroll up by 500 pixels
            js.executeScript("window.scrollBy(0, -500);");

            System.out.println("Scrolled up by 500 pixels");

            Thread.sleep(2000);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }
}
