package cl.duoc.llanquihuetour.app;

import cl.duoc.llanquihuetour.exception.RutInvalidoException;
import cl.duoc.llanquihuetour.interfaces.Registrable;
import cl.duoc.llanquihuetour.model.*;
import cl.duoc.llanquihuetour.utils.GestorArchivos;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   SISTEMA DE GESTIÓN MODULAR - LLANQUIHUE TOUR   ");
        System.out.println("==================================================\n");

        // 1. Colección polimórfica (List<Registrable>)
        List<Registrable> entidadRegistradas = new ArrayList<>();

        // 2. Cargar clientes desde archivo externo
        List<Cliente> clientesDesdeTxt = GestorArchivos.cargarClientesDesdeArchivo("data/clientes.txt");
        entidadRegistradas.addAll(clientesDesdeTxt);

        // 3. Crear instancias de Guía y Proveedor
        try {
            GuiaTuristico guia1 = new GuiaTuristico(
                    "Carlos Mendoza",
                    new Rut(15444333, 'K'),
                    new Direccion("Av. Costanera", "120", "Llanquihue"),
                    "Trekking Volcán Osorno",
                    "Español / Inglés"
            );

            ProveedorAlojamiento prov1 = new ProveedorAlojamiento(
                    "Marta Silva",
                    new Rut(12999888, '4'),
                    new Direccion("Ruta V-50", "Km 4", "Frutillar"),
                    "Cabañas Lago Azul",
                    12
            );

            entidadRegistradas.add(guia1);
            entidadRegistradas.add(prov1);

        } catch (RutInvalidoException e) {
            System.err.println("Error de validación: " + e.getMessage());
        }

        // 4. Recorrido Polimórfico e instanceof
        System.out.println("\n--- 1. RECORRIDO POLIMÓRFICO DE ENTIDADES ---");
        for (Registrable reg : entidadRegistradas) {
            reg.mostrarDatos(); // Llamada polimórfica

            if (reg instanceof Cliente) {
                System.out.println("   -> Categoría: Cliente Frecuente");
            } else if (reg instanceof GuiaTuristico) {
                System.out.println("   -> Categoría: Guía Autorizado");
            } else if (reg instanceof ProveedorAlojamiento) {
                System.out.println("   -> Categoría: Socio Estratégico de Alojamiento");
            }
            System.out.println("--------------------------------------------------");
        }

        // 5. Gestión de HashMap para Paquetes Turísticos
        Map<String, PaqueteTuristico> catalogoTours = new HashMap<>();

        GuiaTuristico guiaDisponible = null;
        for (Registrable r : entidadRegistradas) {
            if (r instanceof GuiaTuristico) {
                guiaDisponible = (GuiaTuristico) r;
                break;
            }
        }

        PaqueteTuristico tour1 = new PaqueteTuristico("PAK-001", "Ruta Gastronómica Frutillar", 35000, guiaDisponible);
        PaqueteTuristico tour2 = new PaqueteTuristico("PAK-002", "Ascenso y Trekking Volcán Osorno", 65000, guiaDisponible);

        catalogoTours.put(tour1.getCodigo(), tour1);
        catalogoTours.put(tour2.getCodigo(), tour2);

        System.out.println("\n--- 2. CATÁLOGO DE PAQUETES TURÍSTICOS (HashMap) ---");
        for (Map.Entry<String, PaqueteTuristico> entry : catalogoTours.entrySet()) {
            System.out.println("Clave: " + entry.getKey() + " => " + entry.getValue());
        }

        System.out.println("\n==================================================");
        System.out.println("   EJECUCIÓN FINALIZADA CON ÉXITO - LLANQUIHUE TOUR");
        System.out.println("==================================================");
    }
}
