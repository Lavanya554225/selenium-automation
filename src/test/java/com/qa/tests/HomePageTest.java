package com.qa.tests;


import org.testng.annotations.*;

public class HomePageTest {

    @BeforeClass
    public void beforeClass() {
        System.out.println("HomePageTest - Before Class");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("HomePageTest - Before Method");
    }

    @Test
    public void verifyTitle() {
        System.out.println("HomePageTest - Verify Title");
    }

    @Test
    public void verifyMenu() {
        System.out.println("HomePageTest - Verify Menu");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("HomePageTest - After Method");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("HomePageTest - After Class");
    }
}
