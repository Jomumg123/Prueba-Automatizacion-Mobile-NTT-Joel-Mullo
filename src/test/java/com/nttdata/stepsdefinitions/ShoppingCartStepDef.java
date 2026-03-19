package com.nttdata.stepsdefinitions;

import com.nttdata.steps.ShoppingCartSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class ShoppingCartStepDef {

    @Steps
    ShoppingCartSteps shoppingCartSteps;
    
    private int expectedUnits = 0;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        shoppingCartSteps.validarCargaGaleria();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoUNIDADESDelSiguienteProducto(int unidades, String producto) {
        expectedUnits = unidades;
        shoppingCartSteps.agregarProducto(unidades, producto);
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validoElCarritoDeCompraActualiceCorrectamente() {
        shoppingCartSteps.validarCarrito(expectedUnits);
    }
}
