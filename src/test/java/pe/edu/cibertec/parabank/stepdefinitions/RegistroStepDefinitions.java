package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElMensaje;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.tasks.RegistrarClienteNuevo;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {

    /** Paso compartido por cuentas.feature y pagos.feature (Background). */
    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esUnClienteRegistrado(Actor actor) {
        Cliente cliente = DatosDePrueba.clienteValido();
        System.out.println("Usuario generado: " + cliente.usuario());
        actor.remember(ClavesMemoria.USUARIO, cliente.usuario());
        actor.wasAbleTo(RegistrarClienteNuevo.como(cliente));
    }

    @When("completa el formulario de registro con los siguientes datos")
    public void completaElFormularioDeRegistro(Cliente cliente) {
        // si la tabla no trae usuario, se genera uno nuevo en cada ejecución
        Cliente aRegistrar = cliente.usuario().isBlank()
                ? cliente.conUsuario(DatosDePrueba.usuarioAleatorio())
                : cliente;
        System.out.println("Usuario generado: " + aRegistrar.usuario());

        Actor actor = theActorInTheSpotlight();
        actor.remember(ClavesMemoria.USUARIO, aRegistrar.usuario());
        actor.attemptsTo(RegistrarCliente.con(aRegistrar));
    }

    @Then("debería ver el título de bienvenida con su usuario")
    public void deberiaVerElTituloDeBienvenida() {
        Actor actor = theActorInTheSpotlight();
        String usuario = actor.recall(ClavesMemoria.USUARIO);
        actor.attemptsTo(
                Ensure.that(ElTitulo.deLaPagina()).isEqualTo("Welcome " + usuario)
        );
    }

    @Then("debería ver la confirmación {string}")
    public void deberiaVerLaConfirmacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensaje.deBienvenida()).isEqualTo(mensaje)
        );
    }

    @Then("debería ver el error de registro {string}")
    public void deberiaVerElErrorDeRegistro(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensaje.deError()).contains(mensaje)
        );
    }
}
