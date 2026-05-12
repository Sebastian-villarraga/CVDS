package edu.eci.cvds.patterns.archetype.producto;

import java.math.BigDecimal;

public class Producto {
    private final String nombre;
    private final BigDecimal valorUnitario;
    private final int cantidad;

    public Producto(String nombre, BigDecimal valorUnitario, int cantidad) {
        this.nombre = nombre;
        this.valorUnitario = valorUnitario;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getValorUnitario() {
        return valorUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal calcularTotal() {
        return valorUnitario.multiply(BigDecimal.valueOf(cantidad));
    }
}
