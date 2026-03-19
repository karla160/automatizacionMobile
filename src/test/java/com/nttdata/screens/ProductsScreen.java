package com.nttdata.screens;

import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsScreen extends PageObject {

    private final By productBackpack = By.xpath("//android.widget.ImageView[@content-desc='Sauce Labs Backpack']");
    private final By btnAddToCart = By.xpath("//android.widget.Button[@content-desc='Tap to add product to cart']");
    private final By btnIncreaseQuantity = By.xpath("//android.widget.ImageView[@content-desc='Increase item quantity']");
    private final By cartIcon = By.xpath("//android.widget.ImageView[@content-desc='Displays number of items in your cart']");
    private final By btnGoToCart = By.xpath("//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/cartTV']");
    private final By totalProducts = By.xpath("//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/itemsTV']");

    private WebDriverWait getWait(int seconds) {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(seconds));
    }

    private boolean isVisible(By locator, int seconds) {
        try {
            getWait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // public void asegurarQueEstoyEnGaleria() {
    //     if (isVisible(productBackpack, 5)) {
    //         return;
    //     }

    //     for (int i = 0; i < 4; i++) {
    //         getDriver().navigate().back();
    //         if (isVisible(productBackpack, 3)) {
    //             return;
    //         }
    //     }

    //     AndroidDriver driver = (AndroidDriver) getDriver();
    //     driver.terminateApp("com.saucelabs.mydemoapp.android");
    //     driver.activateApp("com.saucelabs.mydemoapp.android");

    //     getWait(15).until(ExpectedConditions.visibilityOfElementLocated(productBackpack));
    // }

    public void validarGaleriaCargada() {
        getWait(20).until(ExpectedConditions.visibilityOfElementLocated(productBackpack));
    }

    public boolean galeriaVisible() {
        return !getDriver().findElements(productBackpack).isEmpty();
    }

    public void abrirProducto(String nombreProducto) {
        By producto = By.xpath("//android.widget.ImageView[@content-desc=\"" + nombreProducto + "\"]");
        getWait(15).until(ExpectedConditions.elementToBeClickable(producto));
        getDriver().findElement(producto).click();
    }

    public void aumentarCantidadHasta(int unidades) {
        if (unidades <= 1) {
            return;
        }

        for (int i = 1; i < unidades; i++) {
            getWait(10).until(ExpectedConditions.elementToBeClickable(btnIncreaseQuantity)).click();
        }
    }

    public void agregarAlCarrito() {
        getWait(10).until(ExpectedConditions.elementToBeClickable(btnAddToCart)).click();
    }

    public void abrirCarrito() {
        getWait(10).until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public int obtenerCantidadTotalProductos() {
    String texto = getWait(10)
            .until(ExpectedConditions.visibilityOfElementLocated(totalProducts))
            .getText()
            .trim();

    String numero = texto.replaceAll("[^0-9]", "");
    return Integer.parseInt(numero);
}
}