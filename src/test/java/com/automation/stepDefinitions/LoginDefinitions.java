package com.automation.stepDefinitions;

import com.automation.services.LoginService;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginDefinitions {

    @When("cuando introduzco los datos validos")
    public void cuandoIntroduzcoLosDatosValidos() {
        LoginService.loginValido();
    }

    @Then("visualizo que ingrese a mi cuenta")
    public void visualizoQueIngreseAMiCuenta() {
        LoginService.verificarLoginExitoso();
    }

    @When("cuando introduzco los datos invalidos")
    public void cuandoIntroduzcoLosDatosInvalidos() {
        LoginService.loginInvalido();
    }

    @Then("visualizo mensaje de error de ingreso")
    public void visualizoMensajeDeErrorDeIngreso() {
        LoginService.verificarMensajeError();
    }
}
