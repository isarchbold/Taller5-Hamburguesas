package uniandes.dpoo.hamburguesas.tests;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoMenuTest {

    @Test
    @DisplayName("Nombre y precio del producto base")
    void nombreYPrecio() {
        ProductoMenu p = new ProductoMenu("papas medianas", 5500);
        assertEquals("papas medianas", p.getNombre());
        assertEquals(5500, p.getPrecio());
    }

    @Test
    @DisplayName("Texto de factura incluye nombre y precio")
    void textoFacturaBasico() {
        ProductoMenu p = new ProductoMenu("gaseosa", 5000);
        String factura = p.generarTextoFactura();
        assertTrue(factura.contains("gaseosa"));
        assertTrue(factura.contains("5000"));
    }
}
