package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.SALDO_DE_CUENTA;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.NUEVA_CUENTA;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.SALDO_INICIAL;

public class ElSaldo {

    /**
     * Diferencia entre el saldo actual de la nueva cuenta (Accounts Overview) y el saldo
     * que el actor recordó antes de transferir. Devuelve un texto como "$50.00".
     */
    public static Question<String> incrementoDeLaNuevaCuenta() {
        return Question.about("cuánto aumentó el saldo de la nueva cuenta").answeredBy(actor -> {
            String cuenta = actor.recall(NUEVA_CUENTA);
            String inicial = actor.recall(SALDO_INICIAL);
            String actual = SALDO_DE_CUENTA.of(cuenta).resolveFor(actor).waitUntilVisible().getText();

            BigDecimal incremento = aNumero(actual).subtract(aNumero(inicial)).setScale(2, RoundingMode.HALF_UP);
            return "$" + incremento.toPlainString();
        });
    }

    private static BigDecimal aNumero(String importe) {
        return new BigDecimal(importe.replace("$", "").replace(",", "").trim());
    }

    private ElSaldo() {
    }
}
