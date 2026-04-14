package edu.pe.cibertec.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

import static edu.pe.cibertec.ui.LoginPage.INPUT_EMAIL;
import static edu.pe.cibertec.ui.LoginPage.INPUT_PASSWORD;

public class IniciarSesionComo implements Task {

    private final String email;
    private final String pwd;

    public IniciarSesionComo(String email, String pwd) {
        this.email = email;
        this.pwd = pwd;
    }

    public static IniciarSesionComo conCredenciales(String email, String pwd) {
        return Tasks.instrumented(IniciarSesionComo.class, email, pwd);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(email).into(INPUT_EMAIL),
                Enter.theValue(pwd).into(INPUT_PASSWORD)
        );
    }
}