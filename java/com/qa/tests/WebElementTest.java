package com.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        // Locate username field
        WebElement username =
            driver.findElement(By.id("user-name"));

        // Check visibility
        System.out.println(
            "Username visible: " +
            username.isDisplayed());

        // Check enabled status
        System.out.println(
            "Username enabled: " +
            username.isEnabled());

        // Enter incorrect username
        username.sendKeys("wrong_user");

        // Clear existing value
        username.clear();

        // Enter correct username
        username.sendKeys("standard_user");

        // Locate password
        WebElement password =
            driver.findElement(By.id("password"));

        password.sendKeys("secret_sauce");

        // Check login button
        WebElement login =
            driver.findElement(By.id("login-button"));

        System.out.println(
            "Login button visible: " +
            login.isDisplayed());

        System.out.println(
            "Login button enabled: " +
            login.isEnabled());

        // Click login
        login.click();

        // Get page title
        String title =
            driver.findElement(By.className("title"))
                  .getText();

        System.out.println("Page title: " + title);

        if (title.equals("Products")) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }

        driver.quit();
    }
}