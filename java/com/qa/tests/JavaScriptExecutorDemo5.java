package com.qa.tests;



import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorDemo5 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            // Open local HTML file
            File file = new File("hiddenElement.html");

            driver.get(file.toURI().toString());

            driver.manage().window().maximize();

            // Initialize JavascriptExecutor
            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            // Locate hidden element
            WebElement element =
                    driver.findElement(By.id("hiddenInput"));

            // Check initial visibility
            System.out.println(
                    "Before JavaScript: " + element.isDisplayed()
            );
            
            Thread.sleep(3000);

            // Make hidden element visible
            js.executeScript(
                    "arguments[0].style.display='block';",
                    element
            );

            // Verify visibility
            System.out.println(
                    "After JavaScript: " + element.isDisplayed()
            );

            Thread.sleep(3000);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            driver.quit();
        }
    }
}