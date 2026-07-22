package com.automation.pages;

import com.automation.constants.HomeConstants;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean searchIsDisplayed() {
        return isDisplayed(HomeConstants.SEARCH_INPUT);
    }
    public boolean carrouselIsDisplayed() {
        return isDisplayed(HomeConstants.CARROUSEL);
    }
    public boolean navbarIsDisplayed() {
        return isDisplayed(HomeConstants.NAVBAR);
    }
    public boolean myAccountDropdownIsDisplayed() {
        return isDisplayed(HomeConstants.MY_ACCOUNT);
    }
    public void gotoLogin() {
        click(HomeConstants.MY_ACCOUNT);
        click(HomeConstants.LOGIN);
    }
    public void gotoRegister() {
        click(HomeConstants.MY_ACCOUNT);
        click(HomeConstants.REGISTER);
    }
    public void gotoLogout() {
        click(HomeConstants.MY_ACCOUNT);
        click(HomeConstants.LOGOUT);
    }
}