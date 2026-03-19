package com.nttdata.steps;

import com.nttdata.screens.CartBadgeScreen;
import com.nttdata.screens.ProductDetailsScreen;
import com.nttdata.screens.ProductsGalleryScreen;
import org.junit.Assert;

public class ShoppingCartSteps {

    ProductsGalleryScreen galleryScreen;
    ProductDetailsScreen detailsScreen;
    CartBadgeScreen cartBadgeScreen;

    public void validarCargaGaleria() {
        Assert.assertTrue("La galería de productos no cargó correctamente", galleryScreen.isGalleryLoaded());
    }

    public void agregarProducto(int unidades, String producto) {
        galleryScreen.clickProduct(producto);
        detailsScreen.setQuantity(unidades);
        detailsScreen.addToCart();
    }

    public void validarCarrito(int expectedUnits) {
        int actualUnits = cartBadgeScreen.getCartCount();
        Assert.assertEquals("El carrito no tiene la cantidad esperada", expectedUnits, actualUnits);
    }
}
