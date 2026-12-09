package com.qa.tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class LoginTestDemo {

    @Test
    public void validLogin() {

        System.out.println("Executing valid login test");

    }

    @Test
    public void invalidLogin() {

        System.out.println("Executing invalid login test");

        throw new AssertionError("Login test failed");

    }
}
