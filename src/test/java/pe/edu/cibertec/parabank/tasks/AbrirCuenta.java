package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.interactions.RecordarTexto.de;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaMenu.OPCION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaNuevaCuenta.*;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResultado.TITULO_RESULTADO;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.NUEVA_CUENTA;

public class AbrirCuenta {

    /** Abre una cuenta del tipo indicado y guarda el número de la nueva cuenta en la memoria del actor. */
    public static Performable deTipo(String tipo) {
        return Task.where("{0} abre una nueva cuenta de tipo " + tipo,
                Click.on(OPCION.of("Open New Account")),
                WaitUntil.the(TIPO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(CUENTAS_DE_ORIGEN, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byVisibleText(tipo).from(TIPO_CUENTA),
                Click.on(BOTON_ABRIR),
                WaitUntil.the(TITULO_RESULTADO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(NUMERO_NUEVA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                de(NUMERO_NUEVA_CUENTA).como(NUEVA_CUENTA)
        );
    }

    private AbrirCuenta() {
    }
}
