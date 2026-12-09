package com.qa.tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        Actions actions = new Actions(driver);

        WebElement button = driver.findElement(By.xpath("//button[text()='Copy Text']"));

        // Perform double-click
        actions.doubleClick(button).perform();

        System.out.println("Double-click performed");

        driver.quit();
    }
}