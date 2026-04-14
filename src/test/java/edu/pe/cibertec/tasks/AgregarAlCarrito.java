package edu.pe.cibertec.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static edu.pe.cibertec.ui.CarritoPage.BUTTON_ADD_TO_CART;
import static edu.pe.cibertec.ui.CarritoPage.BUTTON_SEARCH;
import static edu.pe.cibertec.ui.CarritoPage.INPUT_SEARCH;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class AgregarAlCarrito implements Task {

    private final String producto;

    public AgregarAlCarrito(String producto) {
        this.producto = producto;
    }

    public static AgregarAlCarrito elProducto(String producto) {
        return Tasks.instrumented(AgregarAlCarrito.class, producto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(producto).into(INPUT_SEARCH),
                Click.on(BUTTON_SEARCH),
                WaitUntil.the(BUTTON_ADD_TO_CART.of(producto), isClickable()).forNoMoreThan(10).seconds(),
                Click.on(BUTTON_ADD_TO_CART.of(producto))
        );
    }
}