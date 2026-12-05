package pe.edu.cibertec.parabank.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.targets.Target;

/** Lee el texto de un elemento de la pantalla y lo guarda en la memoria del actor (remember). */
public class RecordarTexto {

    public static Builder de(Target elemento) {
        return new Builder(elemento);
    }

    public static class Builder {
        private final Target elemento;

        private Builder(Target elemento) {
            this.elemento = elemento;
        }

        public Performable como(String clave) {
            return new Guardar(elemento, clave);
        }
    }

    private static class Guardar implements Performable {
        private final Target elemento;
        private final String clave;

        private Guardar(Target elemento, String clave) {
            this.elemento = elemento;
            this.clave = clave;
        }

        @Override
        public <T extends Actor> void performAs(T actor) {
            String valor = elemento.resolveFor(actor).waitUntilVisible().getText().trim();
            actor.remember(clave, valor);
        }
    }

    private RecordarTexto() {
    }
}
