package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaMenu.OPCION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.CUENTA;

public class IrAlResumenDeCuentas {

    /** Abre Accounts Overview y espera a que la tabla (que carga después) muestre la cuenta. */
    public static Performable esperandoLaCuenta(String cuenta) {
        return Task.where("{0} abre Accounts Overview",
                Click.on(OPCION.of("Accounts Overview")),
                WaitUntil.the(CUENTA.of(cuenta), isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private IrAlResumenDeCuentas() {
    }
}
