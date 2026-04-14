package edu.pe.cibertec.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import static edu.pe.cibertec.ui.CarritoPage.CART_TOTAL;

public class ContadorDelCarrito implements Question<String> {

    public static ContadorDelCarrito visible() {
        return new ContadorDelCarrito();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(CART_TOTAL).answeredBy(actor);
    }
}