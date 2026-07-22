package com.automation.pages;

import com.automation.constants.LoginConstants;
import org.openqa.selenium.WebDriver;

public class LoggedPage extends BasePage{

    public LoggedPage(WebDriver driver) {
        super(driver);
    }
    public boolean isMyAccountDisplayed(){
   return isDisplayed(LoginConstants.MY_ACCOUNT_TITLE);
    }
}
