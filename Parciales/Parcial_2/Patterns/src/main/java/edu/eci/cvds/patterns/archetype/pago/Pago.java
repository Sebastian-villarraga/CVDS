package edu.eci.cvds.patterns.archetype.pago;

import java.math.BigDecimal;
import java.util.List;

import edu.eci.cvds.patterns.archetype.producto.Producto;

public class Pago {
    private final String idTransaccion;
    private final List<Producto> productos;
    private final BigDecimal montoTotal;
    private String estado; 
    private String mensajeRespuesta;

    public Pago(String idTransaccion, List<Producto> productos) {
        this.idTransaccion = idTransaccion;
        this.productos = productos;
        this.montoTotal = calcularMontoTotal();
        this.estado = "Declinado";
        this.mensajeRespuesta = "";
    }

    private BigDecimal calcularMontoTotal() {
        return productos.stream()
                .map(Producto::calcularTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public String getIdTransaccion() {
        return idTransaccion;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado, String mensaje) {
        this.estado = estado;
        this.mensajeRespuesta = mensaje;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public String getMensajeRespuesta() {
        return mensajeRespuesta;
    }
}
