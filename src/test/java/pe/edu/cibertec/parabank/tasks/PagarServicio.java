package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaMenu.OPCION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;

public class PagarServicio {

    /** Llena el formulario Bill Pay y pulsa Send Payment (no espera el resultado: lo hacen las Questions). */
    public static Performable a(Beneficiario beneficiario, String monto, String cuentaOrigen) {
        return Task.where("{0} paga " + monto + " a " + beneficiario.nombre() + " desde la cuenta " + cuentaOrigen,
                Click.on(OPCION.of("Bill Pay")),
                WaitUntil.the(BENEFICIARIO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(OPCION_ORIGEN.of(cuentaOrigen), isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                en(BENEFICIARIO, beneficiario.nombre()),
                en(DIRECCION, beneficiario.direccion()),
                en(CIUDAD, beneficiario.ciudad()),
                en(ESTADO, beneficiario.estado()),
                en(CODIGO_POSTAL, beneficiario.codigoPostal()),
                en(TELEFONO, beneficiario.telefono()),
                en(CUENTA, beneficiario.cuenta()),
                en(VERIFICAR_CUENTA, beneficiario.verificacion()),
                en(MONTO, monto),
                SelectFromOptions.byVisibleText(cuentaOrigen).from(CUENTA_ORIGEN),
                Click.on(BOTON_ENVIAR)
        );
    }

    private PagarServicio() {
    }
}
