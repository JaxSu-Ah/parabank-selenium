package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.models.Cliente;

import java.text.Normalizer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    /** Tabla vertical (campo | valor) del formulario de registro -> Cliente. */
    @DataTableType
    public Cliente cliente(DataTable tabla) {
        Map<String, String> d = aMapa(tabla);
        return new Cliente(
                d.get("nombre"), d.get("apellido"), d.get("direccion"), d.get("ciudad"), d.get("estado"),
                d.get("codigo postal"), d.get("telefono"), d.get("ssn"),
                d.get("usuario"), d.get("clave"), d.get("confirmacion"));
    }

    /** Tabla vertical (campo | valor) del formulario Bill Pay -> Beneficiario. */
    @DataTableType
    public Beneficiario beneficiario(DataTable tabla) {
        Map<String, String> d = aMapa(tabla);
        return new Beneficiario(
                d.get("nombre"), d.get("direccion"), d.get("ciudad"), d.get("estado"),
                d.get("codigo postal"), d.get("telefono"), d.get("cuenta"), d.get("verificacion"));
    }

    /**
     * Convierte la tabla vertical en un mapa. Las claves se normalizan (minúsculas y sin tildes)
     * y una celda vacía queda como null, que los modelos transforman en cadena vacía.
     */
    private static Map<String, String> aMapa(DataTable tabla) {
        Map<String, String> datos = new HashMap<>();
        for (List<String> fila : tabla.cells()) {
            String valor = fila.size() > 1 ? fila.get(1) : null;
            datos.put(normalizar(fila.get(0)), valor);
        }
        return datos;
    }

    private static String normalizar(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .trim();
    }
}
