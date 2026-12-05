package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaMenu.OPCION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResultado.TITULO_RESULTADO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.*;

public class TransferirFondos {

    public static Performable de(String monto, String origen, String destino) {
        return Task.where("{0} transfiere " + monto + " dólares de la cuenta " + origen + " a la cuenta " + destino,
                Click.on(OPCION.of("Transfer Funds")),
                WaitUntil.the(MONTO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                // las listas se llenan después de abrir la página
                WaitUntil.the(OPCION_ORIGEN.of(origen), isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(OPCION_DESTINO.of(destino), isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(monto).into(MONTO),
                SelectFromOptions.byVisibleText(origen).from(CUENTA_ORIGEN),
                SelectFromOptions.byVisibleText(destino).from(CUENTA_DESTINO),
                Click.on(BOTON_TRANSFERIR),
                WaitUntil.the(TITULO_RESULTADO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private TransferirFondos() {
    }
}
