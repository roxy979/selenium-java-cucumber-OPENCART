package com.automation.constants;

import org.openqa.selenium.By;

public class LoginConstants {

    public static final By EMAIL =
            By.name("email");
    public static final By PASSWORD =
            By.name("password");
    public static final By LOGIN_BUTTON =
            By.xpath("//input[@value='Login']");
    public static final By ERROR_MESSAGE =
            By.xpath("//div[contains(@class,'alert-danger')]");
    public static final By MY_ACCOUNT_TITLE =
            By.xpath("//h2[text()='My Account']");
}
