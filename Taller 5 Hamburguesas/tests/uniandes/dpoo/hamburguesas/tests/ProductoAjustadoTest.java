package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.Ingrediente;
import uniandes.dpoo.hamburguesas.mundo.ProductoAjustado;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class ProductoAjustadoTest {

    @Test
    @DisplayName("Precio = base + agregados; eliminados no descuentan")
    void precioConAgregadosYEliminados() {
        ProductoMenu base = new ProductoMenu("corral", 14000);
        ProductoAjustado aj = new ProductoAjustado(base);
        Ingrediente queso = new Ingrediente("queso", 2500);
        Ingrediente tocineta = new Ingrediente("tocineta", 2500);
        Ingrediente cebolla = new Ingrediente("cebolla", 1000);

        aj.agregarIngrediente(queso);
        aj.agregarIngrediente(tocineta);
        aj.eliminarIngrediente(cebolla); 

        assertEquals("corral", aj.getNombre());
        assertEquals(14000 + 2500 + 2500, aj.getPrecio());

        String factura = aj.generarTextoFactura();
        assertTrue(factura.contains("+queso"));
        assertTrue(factura.contains("+tocineta"));
        assertTrue(factura.contains("-cebolla"));
        assertTrue(factura.contains(String.valueOf(aj.getPrecio())));
    }
}
