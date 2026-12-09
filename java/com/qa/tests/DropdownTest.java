package com.qa.tests;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(
            "https://www.selenium.dev/selenium/web/formPage.html"
        );

        // Locate dropdown
        WebElement element =
            driver.findElement(By.name("selectomatic"));

        // Create Select object
        Select dropdown = new Select(element);

        // Select option using visible text
        dropdown.selectByVisibleText("Four");

        // Print selected option
        System.out.println(
            "Selected option: " +
            dropdown.getFirstSelectedOption().getText()
        );

        // Print all dropdown options
        List<WebElement> options =
            dropdown.getOptions();

        System.out.println("Available options:");

        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        // Close browser
        driver.quit();
    }
}