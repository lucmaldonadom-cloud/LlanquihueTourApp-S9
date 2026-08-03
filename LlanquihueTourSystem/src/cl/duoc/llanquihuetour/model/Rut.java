package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.exception.RutInvalidoException;

public class Rut {
    private int numero;
    private char dv;

    public Rut(int numero, char dv) throws RutInvalidoException {
        if (numero < 1_000_000 || numero > 99_999_999) {
            throw new RutInvalidoException("Número de RUT fuera de rango válido (" + numero + ").");
        }
        this.numero = numero;
        this.dv = Character.toUpperCase(dv);
    }

    public int getNumero() { return numero; }
    public char getDv() { return dv; }

    @Override
    public String toString() {
        return numero + "-" + dv;
    }
}
