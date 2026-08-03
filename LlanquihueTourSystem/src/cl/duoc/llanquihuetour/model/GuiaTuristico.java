package cl.duoc.llanquihuetour.model;

public class GuiaTuristico extends Persona {
    private String especialidad;
    private String idioma;

    public GuiaTuristico(String nombre, Rut rut, Direccion direccion, String especialidad, String idioma) {
        super(nombre, rut, direccion);
        this.especialidad = especialidad;
        this.idioma = idioma;
    }

    @Override
    public void registrar() {
        System.out.println("[REGISTRO OK] Guía Turístico " + getNombre() + " acreditado.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[GUÍA] " + super.toString() + " | Especialidad: " + especialidad + " | Idioma: " + idioma);
    }

    @Override
    public String obtenerResumen() {
        return "Guía: " + getNombre() + " - " + especialidad;
    }
}