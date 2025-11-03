package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Combo;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ComboTest {

    @Test
    @DisplayName("Precio del combo = suma * (1 - descuento)")
    void precioCombo() {
        ProductoMenu p1 = new ProductoMenu("corral", 14000);
        ProductoMenu p2 = new ProductoMenu("papas grandes", 6900);
        ProductoMenu p3 = new ProductoMenu("gaseosa", 5000);

        ArrayList<ProductoMenu> items = new ArrayList<>();
        items.add(p1);
        items.add(p2);
        items.add(p3);

        Combo c = new Combo("combo especial", 0.095, items);
        int esperado = (int) Math.round((14000 + 6900 + 5000) * (1.0 - 0.095));
        assertEquals(esperado, c.getPrecio());

        String factura = c.generarTextoFactura();
        assertTrue(factura.contains("combo especial"));
        assertTrue(factura.contains(String.valueOf(esperado)));
    }
}