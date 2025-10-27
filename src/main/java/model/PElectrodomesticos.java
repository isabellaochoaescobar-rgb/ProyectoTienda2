package model;

public class PElectrodomesticos extends Producto {
    private int garantiaMeses;

    public PElectrodomesticos(String codigo, String nombre, double precio, int garantiaMeses) {
        if(garantiaMeses<0){
            throw new IllegalArgumentException("Dato no valido.");
        }
        super(codigo, nombre, precio);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }
}
