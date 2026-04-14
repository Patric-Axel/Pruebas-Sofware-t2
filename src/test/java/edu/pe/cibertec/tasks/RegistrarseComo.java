package edu.pe.cibertec.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

import static edu.pe.cibertec.ui.RegistroPage.INPUT_CONFIRM_PASSWORD;
import static edu.pe.cibertec.ui.RegistroPage.INPUT_EMAIL;
import static edu.pe.cibertec.ui.RegistroPage.INPUT_FIRST_NAME;
import static edu.pe.cibertec.ui.RegistroPage.INPUT_LAST_NAME;
import static edu.pe.cibertec.ui.RegistroPage.INPUT_PASSWORD;
import static edu.pe.cibertec.ui.RegistroPage.INPUT_TELEPHONE;

public class RegistrarseComo implements Task {

    private final String nombre;
    private final String apellido;
    private final String email;
    private final String telefono;
    private final String pwd;

    public RegistrarseComo(String nombre, String apellido, String email, String telefono, String pwd) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.pwd = pwd;
    }

    public static RegistrarseComo conDatos(String nombre, String apellido, String email, String telefono, String pwd) {
        return Tasks.instrumented(RegistrarseComo.class, nombre, apellido, email, telefono, pwd);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(nombre).into(INPUT_FIRST_NAME),
                Enter.theValue(apellido).into(INPUT_LAST_NAME),
                Enter.theValue(email).into(INPUT_EMAIL),
                Enter.theValue(telefono).into(INPUT_TELEPHONE),
                Enter.theValue(pwd).into(INPUT_PASSWORD),
                Enter.theValue(pwd).into(INPUT_CONFIRM_PASSWORD)
        );
    }
}