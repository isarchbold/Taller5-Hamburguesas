package uniandes.dpoo.hamburguesas.tests;


import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import uniandes.dpoo.hamburguesas.mundo.*;
import uniandes.dpoo.hamburguesas.excepciones.*;


//Esta es la prueba de Integración
public class RestauranteTest {

    @Test
    @DisplayName("Cargar información desde archivos de data/")
    void cargarInformacionRestaurante() throws HamburguesaException, NumberFormatException, IOException {
        Restaurante r = new Restaurante();

        r.cargarInformacionRestaurante(
            new File("data/ingredientes.txt"),
            new File("data/menu.txt"),
            new File("data/combos.txt")
        );

        ArrayList<ProductoMenu> menu = r.getMenuBase();
        ArrayList<Combo> combos = r.getMenuCombos();
        ArrayList<Ingrediente> ingredientes = r.getIngredientes();

        assertFalse(menu.isEmpty(), "El menú base no debería estar vacío");
        assertFalse(combos.isEmpty(), "Los combos no deberían estar vacíos");
        assertFalse(ingredientes.isEmpty(), "Los ingredientes no deberían estar vacíos");
    }

    @Test
    @DisplayName("Flujo: iniciar pedido, agregar elemento, cerrar y guardar factura")
    void flujoBasicoDePedido() throws HamburguesaException, IOException, YaHayUnPedidoEnCursoException, NoHayPedidoEnCursoException {
        Restaurante r = new Restaurante();

        r.cargarInformacionRestaurante(
            new File("data/ingredientes.txt"),
            new File("data/menu.txt"),
            new File("data/combos.txt")
        );
        assertFalse(r.getMenuBase().isEmpty(), "El menú está vacío; revisa data/menu.txt");

        r.iniciarPedido("Cliente T", "Dirección Z");
        Pedido p = r.getPedidoEnCurso();
        assertNotNull(p, "Debe existir un pedido en curso");

        ProductoMenu producto = r.getMenuBase().get(0);
        p.agregarProducto(producto);

        new File("./facturas").mkdirs();

        r.cerrarYGuardarPedido();
        assertNull(r.getPedidoEnCurso(), "Después de cerrar, no debe haber pedido en curso");
    }
    
    
    @Test
    @DisplayName("Excepción: iniciarPedido dos veces lanza YaHayUnPedidoEnCursoException")
    void iniciarPedidoDosVecesLanza() throws YaHayUnPedidoEnCursoException {
        Restaurante r = new Restaurante();

        r.iniciarPedido("A", "Dir A");
        assertThrows(YaHayUnPedidoEnCursoException.class,
            () -> r.iniciarPedido("B", "Dir B"),
            "Debe lanzar excepción si ya hay un pedido en curso");
    }

    @Test
    @DisplayName("Excepción: cerrarYGuardarPedido sin pedido lanza NoHayPedidoEnCursoException")
    void cerrarSinPedidoLanza() {
        Restaurante r = new Restaurante();

        assertThrows(NoHayPedidoEnCursoException.class,
            r::cerrarYGuardarPedido,
            "Debe lanzar excepción si no hay pedido en curso");
    }
}