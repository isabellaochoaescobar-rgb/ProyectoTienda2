package model;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

public class DetalleFactura {
    private int cantidadComprada;
    private List<Producto> listaProductos;
    private double subtotal;


    public DetalleFactura(int cantidadComprada,List<Producto>listaProductos) {
        if(cantidadComprada<1 || subtotal<0){
            throw new IllegalArgumentException("Los datos no son validos.");
        }
        this.cantidadComprada = cantidadComprada;
        this.listaProductos = new  LinkedList<>();
        this.subtotal = calcularSubtotal();

    }

    public int getCantidadComprada() {
        return cantidadComprada;
    }

    public void setCantidadComprada(int cantidadComprada) {
        this.cantidadComprada = cantidadComprada;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public List<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(List<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public double calcularSubtotal(){
        return listaProductos.stream().mapToDouble(m -> m.getPrecio()*cantidadComprada).sum();
    }

    @Override
    public String toString() {
        return "DetalleFactura{" +
                "cantidadComprada=" + cantidadComprada +
                ", listaProductos=" + listaProductos +
                ", subtotal=" + subtotal +
                '}';
    }
}
