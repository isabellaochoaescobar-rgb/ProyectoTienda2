package model;

import java.time.LocalDate;

public class PAlimenticio extends Producto {
    private LocalDate fechaVencimiento;

    public PAlimenticio(String codigo, String nombre, double precio, LocalDate fechaVencimiento) {
        LocalDate fechaMinima = LocalDate.of(2025, 1, 1);
        if(fechaVencimiento.isBefore(fechaMinima)){
            throw new IllegalArgumentException("La fecha de vencimiento expiro.");
        }
        super(codigo, nombre, precio);
        this.fechaVencimiento = fechaVencimiento;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
}
