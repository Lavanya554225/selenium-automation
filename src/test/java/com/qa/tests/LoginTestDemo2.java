package com.qa.tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class LoginTestDemo2 extends BaseTest {

    @Test
    public void verifyInvalidLogin() {

        driver.findElement(
                org.openqa.selenium.By.id("user-name"))
                .sendKeys("invalid_user");

        driver.findElement(
                org.openqa.selenium.By.id("password"))
                .sendKeys("wrong_password");

        driver.findElement(
                org.openqa.selenium.By.id("login-button"))
                .click();

        // Intentionally failing assertion for screenshot testing
        Assert.assertEquals(
                driver.getCurrentUrl(),
                "https://www.saucedemo.com/inventory.html");
    }
}
