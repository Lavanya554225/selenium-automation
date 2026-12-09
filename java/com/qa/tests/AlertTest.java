package com.qa.tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get(
            "https://the-internet.herokuapp.com/javascript_alerts"
        );

        // SIMPLE ALERT
        driver.findElement(
            By.xpath("//button[text()='Click for JS Alert']")
        ).click();

        Alert simpleAlert = driver.switchTo().alert();

        System.out.println(
            "Simple Alert: " + simpleAlert.getText()
        );

        simpleAlert.accept();

        // CONFIRMATION ALERT
        driver.findElement(
            By.xpath("//button[text()='Click for JS Confirm']")
        ).click();

        Alert confirmAlert = driver.switchTo().alert();

        System.out.println(
            "Confirm Alert: " + confirmAlert.getText()
        );

        confirmAlert.dismiss();

        // PROMPT ALERT
        driver.findElement(
            By.xpath("//button[text()='Click for JS Prompt']")
        ).click();

        Alert promptAlert = driver.switchTo().alert();

        promptAlert.sendKeys("Poojitha");

        promptAlert.accept();

        driver.quit();
    }
}
