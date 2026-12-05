package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaTransferencia {

    public static final Target MONTO = Target.the("campo Amount")
            .locatedBy("//input[@id='amount']");
    public static final Target CUENTA_ORIGEN = Target.the("lista From account")
            .locatedBy("//select[@id='fromAccountId']");
    public static final Target CUENTA_DESTINO = Target.the("lista To account")
            .locatedBy("//select[@id='toAccountId']");
    // las listas se cargan después de abrir la página: se espera la opción concreta
    public static final Target OPCION_ORIGEN = Target.the("opción {0} de la cuenta de origen")
            .locatedBy("//select[@id='fromAccountId']/option[normalize-space()='{0}']");
    public static final Target OPCION_DESTINO = Target.the("opción {0} de la cuenta de destino")
            .locatedBy("//select[@id='toAccountId']/option[normalize-space()='{0}']");
    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .locatedBy("//input[@value='Transfer']");
    public static final Target MENSAJE_TRANSFERENCIA = Target.the("mensaje de transferencia")
            .locatedBy("(//div[@id='showResult']//p)[1]");

    private PaginaTransferencia() {
    }
}
