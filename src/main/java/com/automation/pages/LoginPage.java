package com.automation.pages;

import com.automation.constants.LoginConstants;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    public void login(String usuario,String password){

        clear(LoginConstants.EMAIL);
        sendKeys(LoginConstants.EMAIL,usuario);

        clear(LoginConstants.PASSWORD);
        sendKeys(LoginConstants.PASSWORD,password);

        click(LoginConstants.LOGIN_BUTTON);
    }
public boolean cuentaVisible(){
        return isDisplayed(LoginConstants.MY_ACCOUNT_TITLE);
     }
     public boolean mensajeErrorVisible(){
        return isDisplayed(LoginConstants.ERROR_MESSAGE);
     }
}