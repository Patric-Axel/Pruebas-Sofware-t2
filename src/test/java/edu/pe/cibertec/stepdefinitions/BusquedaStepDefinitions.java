package edu.pe.cibertec.stepdefinitions;

import edu.pe.cibertec.questions.ResultadosDeBusqueda;
import edu.pe.cibertec.tasks.BuscarProducto;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import org.junit.Assert;

import java.util.List;

import static edu.pe.cibertec.ui.BusquedaPage.NO_RESULTS_MESSAGE;

public class BusquedaStepDefinitions {

    @Before
    public void setStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("the user is on the OpenCart home page")
    public void theUserIsOnTheOpenCartHomePage() {
        OnStage.theActorCalled("Patric").attemptsTo(
                Open.url("https://naveenautomationlabs.com/opencart/")
        );
    }

    @When("the user searches for the product {string}")
    public void theUserSearchesForTheProduct(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                BuscarProducto.llamado(producto)
        );
    }

    @Then("the user should see at least one result with the name {string}")
    public void theUserShouldSeeAtLeastOneResultWithTheName(String nombreProducto) {
        List<String> resultados = ResultadosDeBusqueda.mostrados()
                .answeredBy(OnStage.theActorInTheSpotlight());

        boolean encontrado = resultados.stream()
                .anyMatch(resultado -> resultado.equalsIgnoreCase(nombreProducto)
                        || resultado.contains(nombreProducto));

        Assert.assertTrue(
                "No se encontró ningún resultado con el nombre: " + nombreProducto,
                encontrado
        );
    }

    @Then("the user should see the no results message {string}")
    public void theUserShouldSeeTheNoResultsMessage(String mensaje) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Text.of(NO_RESULTS_MESSAGE)).contains(mensaje)
        );
    }
}