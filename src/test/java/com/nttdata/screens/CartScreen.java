package com.nttdata.screens;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartScreen extends PageObject {

    private final By anyText = By.xpath("//android.widget.TextView");

    private WebDriverWait getWait() {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(15));
    }

    public boolean carritoTieneProductos() {
        getWait().until(ExpectedConditions.visibilityOfElementLocated(anyText));
        return getDriver().findElements(anyText).size() > 0;
    }
}