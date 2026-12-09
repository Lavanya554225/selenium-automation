package com.qa.tests;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/hovers");

        // Create Actions object
        Actions actions = new Actions(driver);

        // Locate first profile image
        WebElement image = driver.findElement(
            By.xpath("(//div[@class='figure'])[1]")
        );

        // Perform mouse hover
        actions.moveToElement(image).perform();
        Thread.sleep(2000);

        // Print displayed text
        WebElement text = driver.findElement(
            By.xpath("(//div[@class='figcaption']/h5)[1]")
        );

        System.out.println("Hover Text: " + text.getText());

        driver.quit();
    }
}
