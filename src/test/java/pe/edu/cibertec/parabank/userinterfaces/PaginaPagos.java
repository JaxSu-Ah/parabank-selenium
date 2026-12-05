package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

/**
 * Bill Pay genera el atributo id de varios campos de forma dinámica, por eso los
 * localizadores usan el atributo name, que es estable.
 */
public class PaginaPagos {

    public static final Target BENEFICIARIO = Target.the("campo Payee Name")
            .locatedBy("//input[@name='payee.name']");
    public static final Target DIRECCION = Target.the("campo Address")
            .locatedBy("//input[@name='payee.address.street']");
    public static final Target CIUDAD = Target.the("campo City")
            .locatedBy("//input[@name='payee.address.city']");
    public static final Target ESTADO = Target.the("campo State")
            .locatedBy("//input[@name='payee.address.state']");
    public static final Target CODIGO_POSTAL = Target.the("campo Zip Code")
            .locatedBy("//input[@name='payee.address.zipCode']");
    public static final Target TELEFONO = Target.the("campo Phone")
            .locatedBy("//input[@name='payee.phoneNumber']");
    public static final Target CUENTA = Target.the("campo Account #")
            .locatedBy("//input[@name='payee.accountNumber']");
    public static final Target VERIFICAR_CUENTA = Target.the("campo Verify Account")
            .locatedBy("//input[@name='verifyAccount']");
    public static final Target MONTO = Target.the("campo Amount")
            .locatedBy("//input[@name='amount']");
    public static final Target CUENTA_ORIGEN = Target.the("lista From account")
            .locatedBy("//select[@name='fromAccountId']");
    public static final Target OPCION_ORIGEN = Target.the("opción {0} de la cuenta de origen")
            .locatedBy("//select[@name='fromAccountId']/option[normalize-space()='{0}']");
    public static final Target BOTON_ENVIAR = Target.the("botón Send Payment")
            .locatedBy("//input[@value='Send Payment']");
    public static final Target MENSAJE_PAGO = Target.the("mensaje de pago")
            .locatedBy("(//div[@id='billpayResult']//p)[1]");

    private PaginaPagos() {
    }
}
