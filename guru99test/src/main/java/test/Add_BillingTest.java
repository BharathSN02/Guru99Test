package test;

import java.awt.AWTException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.TestData;

public class Add_BillingTest extends BaseTest {

	 @Test(priority = 1)
	    public void testAddCustomer() {

	        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add Customer"))).click();

	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[text()='Done']"))).click();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("fname"))).sendKeys("Bharath");
	        driver.findElement(By.id("lname")).sendKeys("SN");
	        driver.findElement(By.id("email")).sendKeys("bharath@test.com");
	        driver.findElement(By.name("addr")).sendKeys("Trivandrum");
	        driver.findElement(By.id("telephoneno")).sendKeys("9876543210");

	        driver.findElement(By.name("submit")).click();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3")));

	        // Capture Customer ID
	        TestData.customerId = wait.until(
	        	    ExpectedConditions.visibilityOfElementLocated(By.tagName("h3"))
	        	).getText();

	        	System.out.println("Customer ID: " + TestData.customerId);

	        Assert.assertTrue(driver.getPageSource().contains("Customer ID"));

	        driver.get("https://demo.guru99.com/telecom/index.html");
	    }

	    @Test(priority = 2)
	    public void testAddTariffPlan() {

	        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add Tariff Plan"))).click();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("rental1"))).sendKeys("500");
	        driver.findElement(By.id("local_minutes")).sendKeys("100");
	        driver.findElement(By.id("inter_minutes")).sendKeys("50");
	        driver.findElement(By.id("sms_pack")).sendKeys("100");
	        driver.findElement(By.id("minutes_charges")).sendKeys("1");
	        driver.findElement(By.id("inter_charges")).sendKeys("2");
	        driver.findElement(By.id("sms_charges")).sendKeys("1");

	        driver.findElement(By.name("submit")).click();

	        
	        Assert.assertTrue(driver.getPageSource().contains("Congratulation"));

	        driver.get("https://demo.guru99.com/telecom/index.html");
	    }

	    @Test(priority = 3)
	    public void addTariffPlanToCustomer() throws InterruptedException, AWTException {

	        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add Tariff Plan to Customer"))).click();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("customer_id")))
	                .sendKeys(TestData.customerId);

	        driver.findElement(By.name("submit")).click();
	        Thread.sleep(1000);
	        JavascriptExecutor js=(JavascriptExecutor) driver;
	    	js.executeScript("window.scrollBy(0,400)");

	        //wait.until(ExpectedConditions.elementToBeClickable(By.id("sele"))).click();

	        driver.findElement(By.name("submit")).click();

	     
	        Assert.assertTrue(driver.getPageSource().contains("assigned"));

	        driver.get("https://demo.guru99.com/telecom/index.html");
	    }

	    @Test(priority = 4)
	    public void billingTest() {

	        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Pay Billing"))).click();

	        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("customer_id")))
	                .sendKeys(TestData.customerId);

	        driver.findElement(By.name("submit")).click();

	        
	        Assert.assertTrue(driver.getPageSource().contains("Customer ID"));

	        System.out.println("Billing Test Passed");
	    }
	
}