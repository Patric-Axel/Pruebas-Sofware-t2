package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.tasks.IniciarSesionComo;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;

import static edu.pe.cibertec.ui.LoginPage.ALERT_WARNING;
import static edu.pe.cibertec.ui.LoginPage.BUTTON_LOGIN;
import static edu.pe.cibertec.ui.LoginPage.HEADING_MY_ACCOUNT;

public class LoginStepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user navigates to the login page")
    public void theUserNavigatesToTheLoginPage() {
        OnStage.theActorCalled("Patric").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/login")
        );
    }

    @When("the user enters email {string} and password {string}")
    public void theUserEntersEmailAndPassword(String email, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesionComo.conCredenciales(email, password)
        );
    }

    @And("clicks on the login button")
    public void clicksOnTheLoginButton() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(BUTTON_LOGIN)
        );
    }

    @Then("the user should see the name {string} in the page header")
    public void theUserShouldSeeTheNameInThePageHeader(String nombre) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(HEADING_MY_ACCOUNT)).contains("My Account")
        );
    }

    @Then("the user should see the warning message {string}")
    public void theUserShouldSeeTheWarningMessage(String mensaje) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(ALERT_WARNING)).contains(mensaje)
        );
    }
}