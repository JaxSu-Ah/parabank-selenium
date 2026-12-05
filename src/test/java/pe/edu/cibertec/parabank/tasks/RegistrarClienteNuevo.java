package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.TITULO_BIENVENIDA;

/**
 * Flujo completo: abre ParaBank, entra a Register, reutiliza la Task RegistrarCliente
 * y espera la pantalla de bienvenida (el cliente queda con la sesión iniciada).
 */
public class RegistrarClienteNuevo {

    public static Performable como(Cliente cliente) {
        return Task.where("{0} se registra como cliente nuevo",
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.con(cliente),
                WaitUntil.the(TITULO_BIENVENIDA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private RegistrarClienteNuevo() {
    }
}
