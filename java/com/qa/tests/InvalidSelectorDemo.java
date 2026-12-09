package com.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvalidSelectorDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.saucedemo.com/");
            driver.manage().window().maximize();

            System.out.println("SauceDemo opened");

            // Try an incorrect XPath
            try {
                driver.findElement(
                    By.xpath("//input[@id='user-name'")
                );

            } catch (Exception e) {
                System.out.println(
                    "Expected failure: " +
                    e.getClass().getSimpleName());
            }

            // Correct XPath
            WebElement username = driver.findElement(
                By.xpath("//input[@id='user-name']")
            );

            username.sendKeys("standard_user");

            System.out.println(
                "Username entered successfully");

        } finally {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
    
} 

