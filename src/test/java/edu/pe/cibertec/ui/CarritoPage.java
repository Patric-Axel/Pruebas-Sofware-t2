package edu.pe.cibertec.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {

    public static final Target INPUT_SEARCH = Target.the("campo de búsqueda")
            .located(By.name("search"));

    public static final Target BUTTON_SEARCH = Target.the("botón buscar")
            .located(By.cssSelector("#search button"));

    public static final Target BUTTON_ADD_TO_CART = Target.the("botón agregar al carrito del producto {0}")
            .locatedBy("//div[contains(@class,'product-thumb')][.//h4/a[normalize-space()='{0}']]//button[contains(@onclick,'cart.add')]");

    public static final Target CART_TOTAL = Target.the("contador del carrito")
            .located(By.id("cart-total"));

    public static final Target PRODUCT_IN_CART = Target.the("producto {0} en la lista del carrito")
            .locatedBy("//div[@id='content']//table//td[contains(@class,'text-left')]/a[normalize-space()='{0}']");
}