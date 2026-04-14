package edu.pe.cibertec.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target INPUT_EMAIL = Target.the("campo email").located(By.id("input-email"));

    public static final Target INPUT_PASSWORD = Target.the("campo password").located(By.id("input-password"));

    public static final Target BUTTON_LOGIN = Target.the("boton login").located(By.cssSelector("input.btn.btn-primary"));

    public static final Target ALERT_WARNING = Target.the("mensaje de warning").located(By.cssSelector(".alert.alert-danger.alert-dismissible"));

    public static final Target HEADING_MY_ACCOUNT = Target.the("encabezado My Account").located(By.xpath("//div[@id='content']//h2[contains(normalize-space(),'My Account')]"));

}

