package cl.duoc.llanquihuetour.interfaces;

/**
 * Contrato de comportamiento para las entidades registrables.
 */
public interface Registrable {
    void registrar();
    void mostrarDatos();
    String obtenerResumen();
}