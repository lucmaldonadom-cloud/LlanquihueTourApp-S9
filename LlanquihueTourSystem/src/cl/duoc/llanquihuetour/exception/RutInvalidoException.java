package cl.duoc.llanquihuetour.exception;

/**
 * Excepción personalizada para errores en la validación de RUT.
 */
public class RutInvalidoException extends Exception {
    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}
