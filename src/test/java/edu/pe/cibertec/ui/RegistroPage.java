package edu.pe.cibertec.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegistroPage {

    public static final Target INPUT_FIRST_NAME = Target.the("campo nombre")
            .located(By.id("input-firstname"));

    public static final Target INPUT_LAST_NAME = Target.the("campo apellido")
            .located(By.id("input-lastname"));

    public static final Target INPUT_EMAIL = Target.the("campo email")
            .located(By.id("input-email"));

    public static final Target INPUT_TELEPHONE = Target.the("campo telefono")
            .located(By.id("input-telephone"));

    public static final Target INPUT_PASSWORD = Target.the("campo password")
            .located(By.id("input-password"));

    public static final Target INPUT_CONFIRM_PASSWORD = Target.the("campo confirmar password")
            .located(By.id("input-confirm"));

    public static final Target CHECKBOX_PRIVACY_POLICY = Target.the("checkbox privacy policy")
            .located(By.name("agree"));

    public static final Target BUTTON_CONTINUE = Target.the("boton continue")
            .located(By.cssSelector("input.btn.btn-primary"));

    public static final Target LABEL_SUCCESS_MESSAGE = Target.the("mensaje de registro exitoso")
            .located(By.cssSelector("#content h1"));
}