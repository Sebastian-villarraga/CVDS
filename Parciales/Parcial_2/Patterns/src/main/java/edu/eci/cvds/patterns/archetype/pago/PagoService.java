package edu.eci.cvds.patterns.archetype.pago;

import java.math.BigDecimal;
import java.util.List;

import edu.eci.cvds.patterns.archetype.producto.Producto;

public class PagoService {

    public Pago procesarPago(String idTransaccion, List<Producto> productos, BigDecimal montoPropuesto) throws Exception {
        BigDecimal montoCalculado = productos.stream()
                .map(Producto::calcularTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (montoCalculado.compareTo(montoPropuesto) != 0) {
            throw new Exception("El monto total no coincide con el monto propuesto.");
        }

        Pago pago = new Pago(idTransaccion, productos);

        pago.setEstado("Aprobado", "Pago exitoso");

        return pago;
    }

    public Pago consultarPago(String idTransaccion, List<Pago> pagos) {
        for (Pago pago : pagos) {
            if (pago.getIdTransaccion().equals(idTransaccion)) {
                return pago;
            }
        }
        return null; // No se encuentra el pago
    }
}
