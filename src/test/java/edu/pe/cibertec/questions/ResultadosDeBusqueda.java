package edu.pe.cibertec.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import java.util.ArrayList;
import java.util.List;

import static edu.pe.cibertec.ui.BusquedaPage.PRODUCT_RESULT_NAMES;

public class ResultadosDeBusqueda implements Question<List<String>> {

    public static ResultadosDeBusqueda mostrados() {
        return new ResultadosDeBusqueda();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        return new ArrayList<>(Text.ofEach(PRODUCT_RESULT_NAMES).answeredBy(actor));
    }
}