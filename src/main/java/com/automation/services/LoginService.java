package com.automation.services;

import com.automation.hooks.Hooks;
import com.automation.pages.LoginPage;
import org.testng.Assert;

public class LoginService {

    private static final LoginPage loginPage =
            new LoginPage(Hooks.getDriver());
    public static void loginValido() {
        String usuario = Hooks.getProperty("username");
        String password = Hooks.getProperty("password");

        loginPage.login(usuario, password);
    }
    public static void loginInvalido() {

        loginPage.login("practica@mail.com", "loginincorrecto"
        );
    }
    public static void verificarLoginExitoso() {
        Assert.assertTrue(loginPage.cuentaVisible(),
                "No se visualiza la página My Account"
        );
    }
    public static void verificarMensajeError() {
        Assert.assertTrue(loginPage.mensajeErrorVisible(),
                "No se visualiza el mensaje de error"
        );
    }
}