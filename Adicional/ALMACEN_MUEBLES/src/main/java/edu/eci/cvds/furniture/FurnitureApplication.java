package edu.eci.cvds.furniture;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación Furniture.
 *
 * <p>
 * Esta clase arranca la aplicación usando Spring Boot.
 * La anotación {@link SpringBootApplication} se encarga de activar
 * la configuración automática y buscar los componentes dentro del proyecto.
 * </p>
 */
@SpringBootApplication
public class FurnitureApplication {

    /**
     * Método principal que inicia la aplicación.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        SpringApplication.run(FurnitureApplication.class, args);
    }
}
