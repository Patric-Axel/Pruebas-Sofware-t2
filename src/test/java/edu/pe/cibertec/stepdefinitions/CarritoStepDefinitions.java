package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.questions.ContadorDelCarrito;
import edu.pe.cibertec.tasks.AgregarAlCarrito;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static edu.pe.cibertec.ui.CarritoPage.CART_TOTAL;
import static edu.pe.cibertec.ui.CarritoPage.PRODUCT_IN_CART;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CarritoStepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @When("the user adds the product {string} to the cart")
    public void theUserAddsTheProductToTheCart(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(producto)
        );
    }

    @Then("the cart should show {string}")
    public void theCartShouldShow(String cantidad) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CART_TOTAL, containsText(cantidad)).forNoMoreThan(10).seconds(),
                Ensure.that(ContadorDelCarrito.visible()).contains(cantidad)
        );
    }

    @And("navigates to the cart")
    public void navigatesToTheCart() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=checkout/cart")
        );
    }

    @Then("the user should see the product {string} in the cart list")
    public void theUserShouldSeeTheProductInTheCartList(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(PRODUCT_IN_CART.of(producto), isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Text.of(PRODUCT_IN_CART.of(producto))).isEqualTo(producto)
        );
    }
}