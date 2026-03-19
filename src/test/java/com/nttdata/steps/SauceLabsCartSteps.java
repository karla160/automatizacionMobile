package com.nttdata.steps;

import com.nttdata.screens.CartScreen;
import com.nttdata.screens.ProductsScreen;
import org.junit.Assert;

public class SauceLabsCartSteps {

    ProductsScreen productsScreen;
    CartScreen cartScreen;
    private int cantidadEsperada;

    public void validarQueEstoyEnLaAplicacion() {
        // productsScreen.asegurarQueEstoyEnGaleria();
        productsScreen.validarGaleriaCargada();
        Assert.assertTrue("No se visualiza la galería de productos", productsScreen.galeriaVisible());
    }

    public void validarProductosEnGaleria() {
        productsScreen.validarGaleriaCargada();
    }

    public void agregarProducto(String producto, int unidades) {
        this.cantidadEsperada = unidades;

        productsScreen.abrirProducto(producto);
        productsScreen.aumentarCantidadHasta(unidades);
        productsScreen.agregarAlCarrito();
        productsScreen.abrirCarrito();
    }

    public void validarCarritoActualizado() {
        int cantidadActual = productsScreen.obtenerCantidadTotalProductos();

        Assert.assertEquals(
                "La cantidad de productos en el carrito no coincide",
                cantidadEsperada,
                cantidadActual
        );
    }
}