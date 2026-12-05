package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaNuevaCuenta {

    public static final Target TIPO_CUENTA = Target.the("lista de tipo de cuenta")
            .locatedBy("//select[@id='type']");
    // la lista de cuentas de origen se llena después de abrir la página
    public static final Target CUENTAS_DE_ORIGEN = Target.the("cuentas de origen")
            .locatedBy("//select[@id='fromAccountId']/option");
    public static final Target BOTON_ABRIR = Target.the("botón Open New Account")
            .locatedBy("//input[@value='Open New Account']");
    public static final Target NUMERO_NUEVA_CUENTA = Target.the("número de la nueva cuenta")
            .locatedBy("//a[@id='newAccountId']");

    private PaginaNuevaCuenta() {
    }
}
