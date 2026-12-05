package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElMensaje;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.tasks.ConsultarCuentaPrincipal;
import pe.edu.cibertec.parabank.tasks.PagarServicio;

import java.math.BigDecimal;
import java.math.RoundingMode;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.CUENTA_PRINCIPAL;

public class PagosStepDefinitions {

    @When("paga {string} dólares al siguiente beneficiario")
    public void pagaAlBeneficiario(String monto, Beneficiario beneficiario) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(ConsultarCuentaPrincipal.enElResumenDeCuentas());   // remember: cuenta principal

        String origen = actor.recall(CUENTA_PRINCIPAL);
        actor.attemptsTo(PagarServicio.a(beneficiario, monto, origen));
    }

    @Then("debería ver el título {string}")
    public void deberiaVerElTitulo(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTitulo.delResultado()).isEqualTo(titulo)
        );
    }

    @Then("debería ver la confirmación del pago a {string} por {string} dólares desde su cuenta principal")
    public void deberiaVerLaConfirmacionDelPago(String beneficiario, String monto) {
        Actor actor = theActorInTheSpotlight();
        String origen = actor.recall(CUENTA_PRINCIPAL);

        // el sitio muestra el monto con dos decimales (45 -> $45.00)
        String montoConDecimales = new BigDecimal(monto).setScale(2, RoundingMode.HALF_UP).toPlainString();
        String esperado = "Bill Payment to " + beneficiario + " in the amount of $" + montoConDecimales
                + " from account " + origen + " was successful.";

        actor.attemptsTo(
                Ensure.that(ElMensaje.delPago()).isEqualTo(esperado)
        );
    }

    @Then("debería ver el error de pago {string}")
    public void deberiaVerElErrorDePago(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensaje.deError()).contains(mensaje)
        );
    }
}
