package com.automation.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Hooks {

    private static WebDriver driver;
    private static Properties properties;

    @Before
   public void setup() throws IOException{
        properties = new Properties();
        properties.load(getClass().getClassLoader().getResourceAsStream("config.properties"));

        ChromeOptions options = new ChromeOptions();

        options.addArguments("start-maximized");
        options.addArguments("--incognito");
        options.setAcceptInsecureCerts(true);

        driver = new ChromeDriver(options);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    }


    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

   public static WebDriver getDriver(){
     return driver;
    }
    public static String getProperty(String property){
        return properties.getProperty(property);
    }
}