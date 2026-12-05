package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {

    public static final Target NOMBRE = Target.the("campo First Name")
            .locatedBy("//input[@id='customer.firstName']");
    public static final Target APELLIDO = Target.the("campo Last Name")
            .locatedBy("//input[@id='customer.lastName']");
    public static final Target DIRECCION = Target.the("campo Address")
            .locatedBy("//input[@id='customer.address.street']");
    public static final Target CIUDAD = Target.the("campo City")
            .locatedBy("//input[@id='customer.address.city']");
    public static final Target ESTADO = Target.the("campo State")
            .locatedBy("//input[@id='customer.address.state']");
    public static final Target CODIGO_POSTAL = Target.the("campo Zip Code")
            .locatedBy("//input[@id='customer.address.zipCode']");
    public static final Target TELEFONO = Target.the("campo Phone")
            .locatedBy("//input[@id='customer.phoneNumber']");
    public static final Target SSN = Target.the("campo SSN")
            .locatedBy("//input[@id='customer.ssn']");
    public static final Target USUARIO = Target.the("campo Username")
            .locatedBy("//input[@id='customer.username']");
    public static final Target CLAVE = Target.the("campo Password")
            .locatedBy("//input[@id='customer.password']");
    public static final Target CONFIRMACION = Target.the("campo Confirm")
            .locatedBy("//input[@id='repeatedPassword']");

    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .locatedBy("//input[@value='Register']");

    // Resultado del registro
    public static final Target TITULO_BIENVENIDA = Target.the("título de bienvenida")
            .locatedBy("//div[@id='rightPanel']//h1[@class='title' and starts-with(normalize-space(),'Welcome')]");
    public static final Target MENSAJE_BIENVENIDA = Target.the("mensaje de cuenta creada")
            .locatedBy("(//div[@id='rightPanel']//p)[1]");

    // Mensajes de error (de registro y de Bill Pay): se filtran los que están visibles
    public static final Target ERRORES = Target.the("mensajes de error del formulario")
            .locatedBy("//div[@id='rightPanel']//*[contains(@class,'error')]");

    private PaginaRegistro() {
    }
}
