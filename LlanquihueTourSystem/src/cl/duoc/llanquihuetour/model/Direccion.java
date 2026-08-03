package cl.duoc.llanquihuetour.model;

public class Direccion {
    private String calle;
    private String numero;
    private String comuna;

    public Direccion(String calle, String numero, String comuna) {
        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;
    }

    public String getCalle() { return calle; }
    public String getNumero() { return numero; }
    public String getComuna() { return comuna; }

    @Override
    public String toString() {
        return calle + " #" + numero + ", " + comuna;
    }
}
