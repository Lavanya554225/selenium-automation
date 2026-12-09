package com.qa.tests;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickDemo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");

        Actions actions = new Actions(driver);

        WebElement button = driver.findElement(
            By.xpath("//span[text()='right click me']")
        );

        // Perform right-click
        actions.contextClick(button).perform();

        System.out.println("Right-click performed successfully");

        driver.quit();
    }
}
