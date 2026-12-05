package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResultado.TITULO_RESULTADO;

public class ElTitulo {

    public static Question<String> deLaPagina() {
        return Question.about("el título de la página")
                .answeredBy(actor -> TITULO.resolveFor(actor).waitUntilVisible().getText());
    }

    /** Título del resultado de abrir cuenta, transferir o pagar (ej. "Account Opened!"). */
    public static Question<String> delResultado() {
        return Question.about("el título del resultado de la operación")
                .answeredBy(actor -> TITULO_RESULTADO.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private ElTitulo() {
    }
}
