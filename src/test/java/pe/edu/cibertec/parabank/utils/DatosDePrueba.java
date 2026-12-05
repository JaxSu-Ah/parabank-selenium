package pe.edu.cibertec.parabank.utils;

import pe.edu.cibertec.parabank.models.Cliente;

import java.util.concurrent.ThreadLocalRandom;

public final class DatosDePrueba {

    public static String usuarioAleatorio() {
        return "alumno" + ThreadLocalRandom.current().nextInt(100_000, 1_000_000);
    }

    /** Cliente con datos válidos y un usuario distinto en cada ejecución. */
    public static Cliente clienteValido() {
        return new Cliente("Ana", "Quispe", "Av. Larco 123", "Trujillo", "La Libertad",
                "13001", "944123456", "123-45-6789",
                usuarioAleatorio(), "Clave123", "Clave123");
    }

    private DatosDePrueba() {
    }
}
