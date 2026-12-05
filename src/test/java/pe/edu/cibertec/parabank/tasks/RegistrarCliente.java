package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

/** Llena el formulario de registro (los campos vacíos se omiten) y pulsa Register. */
public class RegistrarCliente {

    public static Performable con(Cliente cliente) {
        return Task.where("{0} completa el formulario de registro",
                WaitUntil.the(NOMBRE, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                en(NOMBRE, cliente.nombre()),
                en(APELLIDO, cliente.apellido()),
                en(DIRECCION, cliente.direccion()),
                en(CIUDAD, cliente.ciudad()),
                en(ESTADO, cliente.estado()),
                en(CODIGO_POSTAL, cliente.codigoPostal()),
                en(TELEFONO, cliente.telefono()),
                en(SSN, cliente.ssn()),
                en(USUARIO, cliente.usuario()),
                en(CLAVE, cliente.clave()),
                en(CONFIRMACION, cliente.confirmacion()),
                Click.on(BOTON_REGISTRAR)
        );
    }

    private RegistrarCliente() {
    }
}
