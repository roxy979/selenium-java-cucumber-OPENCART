package com.automation.stepDefinitions;

import com.automation.services.HomeService;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class HomeDefinitions {

    @Given("como usuario ingreso a la home")
    public void comoUsuarioIngresoALaHome() {
        HomeService.ingresarHome();
    }

    @Then("la pantalla de la home se muestra correctamente")
    public void laPantallaDeLaHomeSeMuestraCorrectamente() {
        HomeService.verificarHome();
    }

    @And("quiero registrar mi cuenta")
    public void quieroRegistrarMiCuenta() {
        HomeService.irARegistro();
    }

    @And("quiero loguearme en mi cuenta")
    public void quieroLoguearmeEnMiCuenta() {
        HomeService.irALogin();
    }

    @When("quiero desloguearme")
    public void quieroDesloguearme() {
        HomeService.irALogout();
    }
}