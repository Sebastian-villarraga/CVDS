package edu.eci.cvds.patterns.archetype.pago;

import java.text.SimpleDateFormat;
import java.util.Date;

public class fechaValidator {

    public static boolean validarFecha(String fechaStr) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        sdf.setLenient(false); 
        try {
            Date fecha = sdf.parse(fechaStr);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
