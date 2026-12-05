package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.questions.ElMensaje;
import pe.edu.cibertec.parabank.questions.ElSaldo;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.tasks.AbrirCuenta;
import pe.edu.cibertec.parabank.tasks.ConsultarCuentaPrincipal;
import pe.edu.cibertec.parabank.tasks.ConsultarSaldo;
import pe.edu.cibertec.parabank.tasks.IrAlResumenDeCuentas;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.CUENTA_PRINCIPAL;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.NUEVA_CUENTA;

public class CuentasStepDefinitions {

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipo) {
        theActorInTheSpotlight().attemptsTo(
                ConsultarCuentaPrincipal.enElResumenDeCuentas(),   // remember: cuenta principal
                AbrirCuenta.deTipo(tipo)                           // remember: nueva cuenta
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTitulo.delResultado()).isEqualTo(mensaje)
        );
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolares(String monto) {
        Actor actor = theActorInTheSpotlight();
        String origen = actor.recall(CUENTA_PRINCIPAL);
        String destino = actor.recall(NUEVA_CUENTA);

        actor.attemptsTo(
                ConsultarSaldo.inicialDe(destino),                  // remember: saldo antes de transferir
                TransferirFondos.de(monto, origen, destino)
        );
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieron(String monto) {
        Actor actor = theActorInTheSpotlight();
        String origen = actor.recall(CUENTA_PRINCIPAL);
        String destino = actor.recall(NUEVA_CUENTA);

        String esperado = monto + " has been transferred from account #" + origen
                + " to account #" + destino + ".";
        actor.attemptsTo(
                Ensure.that(ElMensaje.deLaTransferencia()).isEqualTo(esperado)
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeberiaAumentarEn(String monto) {
        Actor actor = theActorInTheSpotlight();
        String destino = actor.recall(NUEVA_CUENTA);

        actor.attemptsTo(
                IrAlResumenDeCuentas.esperandoLaCuenta(destino),
                Ensure.that(ElSaldo.incrementoDeLaNuevaCuenta()).isEqualTo(monto)
        );
    }
}
