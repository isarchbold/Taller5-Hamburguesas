package uniandes.dpoo.hamburguesas.tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import uniandes.dpoo.hamburguesas.mundo.Pedido;
import uniandes.dpoo.hamburguesas.mundo.ProductoMenu;

public class PedidoTest {

    @Test
    @DisplayName("Agregar productos y calcular totales")
    void totalesBasicos() {
        Pedido p = new Pedido("Isabela", "Calle 123");
        ProductoMenu p1 = new ProductoMenu("papas medianas", 5500);
        ProductoMenu p2 = new ProductoMenu("gaseosa", 5000);
        p.agregarProducto(p1);
        p.agregarProducto(p2);

        int total = p.getPrecioTotalPedido();
        assertEquals((int) Math.round((5500 + 5000) * 1.19), total);
        
        
        
        String factura = p.generarTextoFactura();
        assertTrue(factura.contains("Isabela"));
        assertTrue(factura.contains("papas medianas"));
        assertTrue(factura.contains("gaseosa"));
        assertTrue(factura.contains(String.valueOf(total)));
    }

    @Test
    @DisplayName("guardarFactura escribe archivo con el contenido de la factura")
    void guardarFactura(@TempDir File tempDir) throws FileNotFoundException {
        Pedido p = new Pedido("Cliente", "Dir 1");
        p.agregarProducto(new ProductoMenu("gaseosa", 5000));
        File out = new File(tempDir, "factura_test.txt");
        p.guardarFactura(out);
        assertTrue(out.exists());

        try (Scanner sc = new Scanner(out).useDelimiter("\\Z")) {
            String contenido = sc.hasNext() ? sc.next() : "";
            assertTrue(contenido.contains("Cliente"));
            assertTrue(contenido.contains("gaseosa"));
            assertTrue(contenido.contains("5000"));
        }
    }
}