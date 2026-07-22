package com.automation.constants;

import org.openqa.selenium.By;

public class HomeConstants {

    public static final By SEARCH_INPUT = By.name("search");
    public static final By SEARCH_BUTTON =
            By.xpath("//*[@id='search']/span/button");
    public static final By CARROUSEL =
            By.id("slideshow0");
    public static final By NAVBAR =
            By.id("menu");
    public static final By MY_ACCOUNT =
            By.xpath("//a[@title='My Account']");
    public static final By LOGIN =
            By.linkText("Login");
    public static final By REGISTER =
            By.linkText("Register");
    public static final By LOGOUT =
            By.linkText("Logout");
}