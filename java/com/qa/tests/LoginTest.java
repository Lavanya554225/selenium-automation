package com.qa.tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Maximize browser
        driver.manage().window().maximize();

        // Enter username
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        // Enter password
        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        // Click login
        driver.findElement(By.id("login-button"))
              .click();

        // Verify successful login
        WebElement title = driver.findElement(
                By.className("title"));

        if (title.getText().equals("Products")) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Login failed!");
        }

        // Close browser
        driver.quit();
    }
}
