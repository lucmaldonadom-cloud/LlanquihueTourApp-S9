package cl.duoc.llanquihuetour.utils;

import cl.duoc.llanquihuetour.exception.RutInvalidoException;
import cl.duoc.llanquihuetour.model.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivos {

    public static List<Cliente> cargarClientesDesdeArchivo(String rutaArchivo) {
        List<Cliente> clientes = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            System.out.println("> Archivo no encontrado: " + rutaArchivo + ". Se iniciará con lista vacía.");
            return clientes;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty() || linea.startsWith("#")) continue;

                String[] datos = linea.split(",");
                if (datos.length == 8) {
                    String nombre = datos[0].trim();
                    int numRut = Integer.parseInt(datos[1].trim());
                    char dv = datos[2].trim().charAt(0);
                    String calle = datos[3].trim();
                    String numDir = datos[4].trim();
                    String comuna = datos[5].trim();
                    String email = datos[6].trim();
                    String fono = datos[7].trim();

                    Rut rut = new Rut(numRut, dv);
                    Direccion dir = new Direccion(calle, numDir, comuna);
                    clientes.add(new Cliente(nombre, rut, dir, email, fono));
                }
            }
            System.out.println("> Datos de clientes cargados correctamente desde el archivo .txt.");
        } catch (IOException | RutInvalidoException | NumberFormatException e) {
            System.err.println("Error al procesar archivo: " + e.getMessage());
        }

        return clientes;
    }
}
