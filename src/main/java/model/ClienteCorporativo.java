package model;

public class ClienteCorporativo extends Cliente {
    private String nit;
    private double descuento;

    public ClienteCorporativo(String nombre, String cedula, String direccion, String nit, double descuento) {
        if(nit==null || nit.isEmpty() || descuento<0){
            throw  new IllegalArgumentException("Datos no validos.");
        }
        super(nombre, cedula, direccion);
        this.nit = nit;
        this.descuento = descuento;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    @Override
    public double calcularDescuento(double total) {
        return total*(descuento/100);
    }
}
