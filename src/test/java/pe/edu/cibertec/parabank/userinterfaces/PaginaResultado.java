package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaResultado {

    /**
     * Cada operación (abrir cuenta, transferir, pagar) tiene un h1 de formulario y otro de
     * resultado oculto. Se apunta al contenedor del resultado de cada una.
     */
    public static final Target TITULO_RESULTADO = Target.the("título del resultado de la operación")
            .locatedBy("#openAccountResult h1.title, #showResult h1.title, #billpayResult h1.title");

    private PaginaResultado() {
    }
}
