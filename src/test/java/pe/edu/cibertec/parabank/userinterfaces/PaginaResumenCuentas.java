package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaResumenCuentas {

    public static final Target PRIMERA_CUENTA = Target.the("primera cuenta del resumen")
            .locatedBy("(//table[@id='accountTable']//a[contains(@href,'activity.htm')])[1]");

    public static final Target CUENTA = Target.the("cuenta {0} del resumen")
            .locatedBy("//table[@id='accountTable']//a[normalize-space()='{0}']");

    public static final Target SALDO_DE_CUENTA = Target.the("saldo de la cuenta {0}")
            .locatedBy("//table[@id='accountTable']//a[normalize-space()='{0}']/ancestor::tr[1]/td[2]");

    private PaginaResumenCuentas() {
    }
}
