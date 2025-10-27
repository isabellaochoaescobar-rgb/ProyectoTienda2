package app;

import model.*;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Aplicacion{
    public static void main(String[] args) {

        // Crear tienda
        Tienda tienda = new Tienda("TiendaUQ", "456", "Norte");

        // Crear clientes
        Cliente cliente1 = new ClienteFrecuente("César Ochoa", "123", "Bogotá", 100, 0.05);
        Cliente cliente2 = new ClienteCorporativo("Empresa X", "789", "Medellín", "NIT", 10);

        tienda.ingresarCliente(cliente1);
        tienda.ingresarCliente(cliente2);

        // Crear productos
        Producto p1 = new PAlimenticio("A001", "Leche", 3000, LocalDate.of(2025, 12, 31));
        Producto p2 = new PElectrodomesticos("E001", "Televisor", 2500000, 12);

        tienda.ingresarProducto(p1);
        tienda.ingresarProducto(p2);

        // Crear detalles de factura
        DetalleFactura detalle1 = new DetalleFactura(2, Arrays.asList(p1));
        DetalleFactura detalle2 = new DetalleFactura(1, Arrays.asList(p2));

        List<DetalleFactura> detalles = Arrays.asList(detalle1, detalle2);

        // Generar factura para cliente frecuente
        String resultado = tienda.generarFactura(1, cliente1, detalles);
        System.out.println(resultado);

        // Mostrar todas las facturas
        tienda.mostrarFacturas();
    }
}

