package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.interactions.RecordarTexto.de;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.SALDO_DE_CUENTA;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.SALDO_INICIAL;

public class ConsultarSaldo {

    /** Guarda en la memoria del actor el saldo de la cuenta antes de operar con ella. */
    public static Performable inicialDe(String cuenta) {
        return Task.where("{0} consulta y recuerda el saldo inicial de la cuenta " + cuenta,
                IrAlResumenDeCuentas.esperandoLaCuenta(cuenta),
                WaitUntil.the(SALDO_DE_CUENTA.of(cuenta), isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                de(SALDO_DE_CUENTA.of(cuenta)).como(SALDO_INICIAL)
        );
    }

    private ConsultarSaldo() {
    }
}
