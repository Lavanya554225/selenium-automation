package com.qa.tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutor {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/large");

        // Convert WebDriver into JavascriptExecutor
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll to the bottom of the webpage
        js.executeScript(
            "window.scrollTo(0, document.body.scrollHeight);"
        );

        System.out.println("Scrolled to the bottom of the page");

        driver.quit();
    }
}
