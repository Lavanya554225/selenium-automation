package com.qa.tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(
            "https://the-internet.herokuapp.com/iframe"
        );

        // Switch into iframe using ID
        driver.switchTo().frame("mce_0_ifr");

        // Locate text editor
        WebElement editor =
            driver.findElement(By.id("tinymce"));

        // Clear existing text
        editor.clear();

        // Enter new text
        editor.sendKeys(
            "Learning Selenium Java Frames"
        );

        System.out.println(
            "Text entered successfully"
        );

        // Return to main webpage
        driver.switchTo().defaultContent();

        // Verify main page heading
        String heading =
            driver.findElement(By.tagName("h3"))
                  .getText();

        System.out.println("Heading: " + heading);

        driver.quit();
    }
}
