package com.automation.services;

import com.automation.hooks.Hooks;
import com.automation.pages.HomePage;
import org.testng.Assert;

public class HomeService {

    private static final HomePage homePage = new HomePage(Hooks.getDriver());
    public static void ingresarHome() {
        Hooks.getDriver().get(Hooks.getProperty("url"));
    }

    public static void verificarHome() {
        Assert.assertTrue(homePage.searchIsDisplayed());
        Assert.assertTrue(homePage.carrouselIsDisplayed());
        Assert.assertTrue(homePage.navbarIsDisplayed());
        Assert.assertTrue(homePage.myAccountDropdownIsDisplayed());
    }
    public static void irALogin() {
        homePage.gotoLogin();
    }
    public static void irARegistro() {
        homePage.gotoRegister();
    }
    public static void irALogout() {
        homePage.gotoLogout();
    }
}