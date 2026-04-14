package edu.pe.cibertec.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BusquedaPage {

    public static final Target INPUT_SEARCH = Target.the("campo de búsqueda")
            .located(By.name("search"));

    public static final Target BUTTON_SEARCH = Target.the("botón buscar")
            .located(By.cssSelector("#search button"));

    public static final Target PRODUCT_RESULT_NAMES = Target.the("nombres de productos encontrados")
            .located(By.cssSelector(".product-thumb h4 a"));

    public static final Target NO_RESULTS_MESSAGE = Target.the("mensaje sin resultados")
            .located(By.xpath("//div[@id='content']//p[contains(normalize-space(),'There is no product that matches the search criteria.')]"));
}