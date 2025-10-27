package model;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.DoubleStream;

public class Factura {
    private int numeroFactura;
    private LocalDate fecha;
    private double total;
    private Cliente cliente;
    private List<DetalleFactura> listaDetalles;

    public Factura(int numeroFactura, LocalDate fecha,Cliente cliente) {
        this.numeroFactura = numeroFactura;
        this.fecha = fecha;
        this.listaDetalles = new LinkedList<>();
        this.total = calcularTotal();
        this.cliente = cliente;

    }

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(int numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = calcularTotal();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    public void agregarDetalle(int cantidadCompra, List<Producto> producto){
        DetalleFactura detalle= new DetalleFactura(cantidadCompra,producto);
        listaDetalles.add(detalle);
        this.total = calcularTotal(); //para actualizar el total de la factura con cada detalle agregado
    }

    public double calcularTotal(){
        return listaDetalles.stream().mapToDouble(m -> m.getSubtotal() - cliente.calcularDescuento(m.calcularSubtotal())).sum();
    }

    public void mostrarFactura() {
        System.out.println("======================================");
        System.out.println("Factura N°: " + numeroFactura);
        System.out.println("Fecha: " + fecha);
        System.out.println(cliente);
        System.out.println("--------------------------------------");
        System.out.println("DETALLES:");
        for (DetalleFactura detalle : listaDetalles) {
            System.out.println(detalle);
        }
        System.out.println("--------------------------------------");
        System.out.println("TOTAL A PAGAR: $" + total);
        System.out.println("======================================");
    }


}
