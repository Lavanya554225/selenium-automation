package com.qa.tests;


import org.testng.annotations.*;

public class LoginTestDemo5 {

    @BeforeClass
    public void beforeClass() {
        System.out.println("LoginTest - Before Class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("LoginTest - Before Method");
    }

    @Test
    public void validLogin() {
        System.out.println("LoginTest - Valid Login");
    }

    @Test
    public void invalidLogin() {
        System.out.println("LoginTest - Invalid Login");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("LoginTest - After Method");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("LoginTest - After Class");
    }
}