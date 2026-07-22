package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {
    protected WebDriver driver;
    public BasePage(WebDriver driver){
        this.driver=driver;
    }
    protected void click(By locator){
        driver.findElement(locator).click();
    }
    protected void sendKeys(By locator,String texto){
        driver.findElement(locator).sendKeys(texto);
    }
    protected void clear(By locator){
        driver.findElement(locator).clear();
    }
    protected boolean isDisplayed (By locator){
        return driver.findElement(locator).isDisplayed();
    }
}