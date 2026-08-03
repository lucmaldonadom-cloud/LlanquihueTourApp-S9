package cl.duoc.llanquihuetour.model;

public class Cliente extends Persona {
    private String email;
    private String telefono;

    public Cliente(String nombre, Rut rut, Direccion direccion, String email, String telefono) {
        super(nombre, rut, direccion);
        this.email = email;
        this.telefono = telefono;
    }

    @Override
    public void registrar() {
        System.out.println("[REGISTRO OK] Cliente " + getNombre() + " registrado exitosamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[CLIENTE] " + super.toString() + " | Email: " + email + " | Teléfono: " + telefono);
    }

    @Override
    public String obtenerResumen() {
        return "Cliente: " + getNombre() + " (" + getRut() + ")";
    }
}