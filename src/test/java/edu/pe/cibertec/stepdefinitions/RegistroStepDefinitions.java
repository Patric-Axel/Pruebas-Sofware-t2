package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.tasks.RegistrarseComo;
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

import static edu.pe.cibertec.ui.RegistroPage.BUTTON_CONTINUE;
import static edu.pe.cibertec.ui.RegistroPage.CHECKBOX_PRIVACY_POLICY;
import static edu.pe.cibertec.ui.RegistroPage.LABEL_SUCCESS_MESSAGE;

public class RegistroStepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user navigates to the register page")
    public void theUserNavigatesToTheRegisterPage() {
        OnStage.theActorCalled("Patric").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/register")
        );
    }

    @When("the user fills the form with first name {string}, last name {string}, email {string}, phone {string} and password {string}")
    public void theUserFillsTheForm(String nombre, String apellido, String email, String telefono, String password) {
        String emailUnico = generarEmailUnico(email);

        OnStage.theActorInTheSpotlight().attemptsTo(
                RegistrarseComo.conDatos(nombre, apellido, emailUnico, telefono, password)
        );
    }

    @And("accepts the privacy policy")
    public void acceptsThePrivacyPolicy() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(CHECKBOX_PRIVACY_POLICY)
        );
    }

    @And("clicks on continue")
    public void clicksOnContinue() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(BUTTON_CONTINUE)
        );
    }

    @Then("the user should see the message {string}")
    public void theUserShouldSeeTheMessage(String mensaje) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(LABEL_SUCCESS_MESSAGE)).contains(mensaje)
        );
    }

    private String generarEmailUnico(String emailBase) {
        String[] partes = emailBase.split("@");
        long timestamp = System.currentTimeMillis();
        return partes[0] + "." + timestamp + "@" + partes[1];
    }
}