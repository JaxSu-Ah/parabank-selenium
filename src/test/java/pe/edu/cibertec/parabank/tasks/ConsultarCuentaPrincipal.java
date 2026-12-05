package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.interactions.RecordarTexto.de;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaMenu.OPCION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.PRIMERA_CUENTA;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.CUENTA_PRINCIPAL;

/** Lee en Accounts Overview el número de la cuenta principal y lo guarda en la memoria del actor. */
public class ConsultarCuentaPrincipal {

    public static Performable enElResumenDeCuentas() {
        return Task.where("{0} identifica su cuenta principal en Accounts Overview",
                Click.on(OPCION.of("Accounts Overview")),
                WaitUntil.the(PRIMERA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                de(PRIMERA_CUENTA).como(CUENTA_PRINCIPAL)
        );
    }

    private ConsultarCuentaPrincipal() {
    }
}
