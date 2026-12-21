
package com.foodexpress.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class FoodExpressTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            // 1. Open Website
            driver.manage().window().maximize();

            driver.get("file:///D:/foodexpress/website/index.html");

            System.out.println("Website Opened Successfully");

            // 2. Display Website Title
            String title = driver.getTitle();

            System.out.println("Website Title: " + title);

            // 3. Verify Website Title
            if (title.contains("FoodExpress")) {
                System.out.println("Website Title Verified");
            } else {
                System.out.println("Website Title Verification Failed");
            }

            // 4. Search Food
            WebElement searchBox = driver.findElement(By.id("search"));

            searchBox.sendKeys("Pizza");

            System.out.println("Pizza Search Completed");

            // 5. Verify Pizza is Available
            WebElement pizzaCard = driver.findElement(
                By.cssSelector(".food-card[data-name='Pizza']")
            );

            if (pizzaCard.isDisplayed()) {
                System.out.println("Pizza Found Successfully");
            }

            // 6. Add Pizza to Cart
            WebElement pizzaButton = pizzaCard.findElement(
                By.tagName("button")
            );

            // Scroll to Pizza Button
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                pizzaButton
            );

            
            // Click Pizza Button
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                pizzaButton
            );
            

            System.out.println("Pizza Added Successfully");

            // 7. Verify Cart Count
            String count = driver.findElement(
                By.id("cart-count")
            ).getText();

            System.out.println("Total Cart Items: " + count);

            if (!count.equals("0")) {
                System.out.println("Cart Count Verified");
            } else {
                System.out.println("Cart Count Verification Failed");
            }

            // 8. Display Total Price
            String total = driver.findElement(
                By.id("total")
            ).getText();

            System.out.println("Total Amount: Rs. " + total);

            // 9. Verify Total Price
            if (!total.isEmpty()) {
                System.out.println("Total Price Verified");
            } else {
                System.out.println("Total Price Verification Failed");
            }

            // 10. Clear Search
            searchBox.clear();

            System.out.println("Search Box Cleared");

            // 11. Search Again
            searchBox.sendKeys("Pizza");

            System.out.println("Search Functionality Tested Again");

            // 12. Final Message
            System.out.println("FoodExpress Testing Completed Successfully");
            
            

        } finally {

           

            System.out.println("Browser Closed Successfully");
        }
    }
}
