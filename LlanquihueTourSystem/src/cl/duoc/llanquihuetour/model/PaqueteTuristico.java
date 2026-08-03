package cl.duoc.llanquihuetour.model;

public class PaqueteTuristico {
    private String codigo;
    private String nombre;
    private double precio;
    private GuiaTuristico guiaAsignado;

    public PaqueteTuristico(String codigo, String nombre, double precio, GuiaTuristico guiaAsignado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.guiaAsignado = guiaAsignado;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public GuiaTuristico getGuiaAsignado() { return guiaAsignado; }

    @Override
    public String toString() {
        String guiaStr = (guiaAsignado != null) ? guiaAsignado.getNombre() : "Pendiente de asignación";
        return "[" + codigo + "] " + nombre + " - $" + String.format("%.0f", precio) + " CLP | Guía: " + guiaStr;
    }
}