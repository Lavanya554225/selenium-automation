package com.qa.tests;



import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandlingTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open parent window
        driver.get(
            "https://the-internet.herokuapp.com/windows"
        );

        // Store parent window ID
        String parentWindow =
            driver.getWindowHandle();

        System.out.println(
            "Parent Window: " + parentWindow
        );

        // Click link to open new window
        driver.findElement(
            By.linkText("Click Here")
        ).click();

        // Get all window IDs
        Set<String> allWindows =
            driver.getWindowHandles();

        System.out.println(
            "Total Windows: " + allWindows.size()
        );

        // Switch to child window
        for (String window : allWindows) {

            if (!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                System.out.println(
                    "Child Title: " + driver.getTitle()
                );

                System.out.println(
                    "Child URL: " + driver.getCurrentUrl()
                );
            }
        }

        // Switch back to parent window
        driver.switchTo().window(parentWindow);

        System.out.println(
            "Parent Title: " + driver.getTitle()
        );

        // Close browser
        driver.quit();
    }
}