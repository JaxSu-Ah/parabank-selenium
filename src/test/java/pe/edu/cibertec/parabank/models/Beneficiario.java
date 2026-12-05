package pe.edu.cibertec.parabank.models;

import static java.util.Objects.requireNonNullElse;

/** Datos del beneficiario del formulario Bill Pay. */
public record Beneficiario(String nombre, String direccion, String ciudad, String estado,
                           String codigoPostal, String telefono, String cuenta, String verificacion) {

    public Beneficiario {
        nombre = requireNonNullElse(nombre, "");
        direccion = requireNonNullElse(direccion, "");
        ciudad = requireNonNullElse(ciudad, "");
        estado = requireNonNullElse(estado, "");
        codigoPostal = requireNonNullElse(codigoPostal, "");
        telefono = requireNonNullElse(telefono, "");
        cuenta = requireNonNullElse(cuenta, "");
        // si no se indica verificación, se repite la cuenta (caso normal)
        verificacion = requireNonNullElse(verificacion, cuenta);
    }
}
