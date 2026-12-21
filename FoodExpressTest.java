
package com.foodexpress.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class FoodExpressTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("file:///D:/foodexpress/website/index.html");

        driver.manage().window().maximize();

        System.out.println("Website Title: " + driver.getTitle());

        // Search Food
        driver.findElement(By.id("search")).sendKeys("Pizza");

        System.out.println("Pizza Search Completed");

        // Add Pizza to Cart
        WebElement pizzaButton = driver.findElement(
            By.cssSelector(".food-card[data-name='Pizza'] button")
        );

        // Scroll and click button
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            pizzaButton
        );

        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].click();",
            pizzaButton
        );

        System.out.println("Pizza Added Successfully");

        // Display Cart Count
        String count = driver.findElement(
            By.id("cart-count")
        ).getText();

        System.out.println("Total Cart Items: " + count);

        // Display Total Price
        String total = driver.findElement(
            By.id("total")
        ).getText();

        System.out.println("Total Amount: Rs. " + total);

//        driver.quit();

        System.out.println("Testing Completed Successfully");
    }
}
