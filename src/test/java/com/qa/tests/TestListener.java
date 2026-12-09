package com.qa.tests;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("Test Failed: " + result.getName());

        WebDriver driver = BaseTest.driver;

        if (driver != null) {

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File(
                    "screenshots/" + result.getName() + ".png");

            try {
                Files.createDirectories(destination.toPath().getParent());

                Files.copy(source.toPath(),
                        destination.toPath(),
                        StandardCopyOption.REPLACE_EXISTING);

                System.out.println("Screenshot saved: "
                        + destination.getAbsolutePath());

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}