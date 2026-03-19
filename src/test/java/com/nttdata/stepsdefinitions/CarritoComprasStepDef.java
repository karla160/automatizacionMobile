package com.nttdata.stepsdefinitions;

import com.nttdata.steps.SauceLabsCartSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class CarritoComprasStepDef {

    @Steps
    SauceLabsCartSteps cartSteps;

    @Given("estoy en la aplicacion de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        cartSteps.validarQueEstoyEnLaAplicacion();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        cartSteps.validarProductosEnGaleria();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoDelSiguienteProducto(Integer unidades, String producto) {
        cartSteps.agregarProducto(producto, unidades);
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        cartSteps.validarCarritoActualizado();
    }
}