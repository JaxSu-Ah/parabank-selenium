package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Function;
import java.util.stream.Collectors;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.MENSAJE_PAGO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.ERRORES;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE_BIENVENIDA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.MENSAJE_TRANSFERENCIA;

/** Mensajes de texto que el actor lee de la pantalla. */
public class ElMensaje {

    public static Question<String> deBienvenida() {
        return leer("el mensaje de cuenta creada", MENSAJE_BIENVENIDA);
    }

    public static Question<String> deLaTransferencia() {
        return leer("el mensaje de la transferencia", MENSAJE_TRANSFERENCIA);
    }

    public static Question<String> delPago() {
        return leer("el mensaje del pago", MENSAJE_PAGO);
    }

    /** Todos los mensajes de error visibles del formulario, separados por " | ". */
    public static Question<String> deError() {
        return Question.about("los mensajes de error visibles").answeredBy(actor -> {
            WebDriver driver = BrowseTheWeb.as(actor).getDriver();
            Function<WebDriver, String> erroresVisibles = d -> {
                String texto = ERRORES.resolveAllFor(actor).stream()
                        .filter(WebElementFacade::isCurrentlyVisible)
                        .map(elemento -> elemento.getText().trim())
                        .filter(t -> !t.isEmpty())
                        .collect(Collectors.joining(" | "));
                return texto.isEmpty() ? null : texto;
            };
            // espera explícita: reintenta hasta 15 segundos a que aparezca algún error
            return new WebDriverWait(driver, Duration.ofSeconds(15))
                    .ignoring(StaleElementReferenceException.class)
                    .until(erroresVisibles);
        });
    }

    private static Question<String> leer(String descripcion, Target elemento) {
        return Question.about(descripcion)
                .answeredBy(actor -> normalizar(elemento.resolveFor(actor).waitUntilVisible().getText()));
    }

    private static String normalizar(String texto) {
        return texto.replaceAll("\\s+", " ").trim();
    }

    private ElMensaje() {
    }
}
