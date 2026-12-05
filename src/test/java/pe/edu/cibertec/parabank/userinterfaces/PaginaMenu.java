package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/** Menú lateral que aparece cuando el cliente ya inició sesión. */
public class PaginaMenu {

    public static final Target OPCION = Target.the("opción {0} del menú")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='{0}']");

    private PaginaMenu() {
    }
}
