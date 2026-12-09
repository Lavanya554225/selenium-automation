package com.qa.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;

public class KeyboardActionsDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/key_presses");

        Actions actions = new Actions(driver);

        WebElement input = driver.findElement(By.id("target"));

        // Type text
        input.sendKeys("Selenium Automation");

        // Select all text
        actions.keyDown(Keys.CONTROL)
               .sendKeys("a")
               .keyUp(Keys.CONTROL)
               .perform();

        // Press Backspace
        actions.sendKeys(Keys.BACK_SPACE).perform();

        System.out.println("Keyboard actions executed");

        driver.quit();
    }
}