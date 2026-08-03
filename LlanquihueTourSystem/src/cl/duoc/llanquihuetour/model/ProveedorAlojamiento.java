package cl.duoc.llanquihuetour.model;

public class ProveedorAlojamiento extends Persona {
    private String nombreHotel;
    private int capacidadHabitaciones;

    public ProveedorAlojamiento(String nombre, Rut rut, Direccion direccion, String nombreHotel, int capacidadHabitaciones) {
        super(nombre, rut, direccion);
        this.nombreHotel = nombreHotel;
        this.capacidadHabitaciones = capacidadHabitaciones;
    }

    @Override
    public void registrar() {
        System.out.println("[REGISTRO OK] Proveedor " + nombreHotel + " asociado.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[PROVEEDOR] " + super.toString() + " | Hotel: " + nombreHotel + " | Capacidad: " + capacidadHabitaciones + " habs.");
    }

    @Override
    public String obtenerResumen() {
        return "Proveedor: " + nombreHotel + " (" + getNombre() + ")";
    }
}
