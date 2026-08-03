# Sistema de Gestión Modular - Llanquihue Tour 🏔️

Prototipo de software orientado a objetos diseñado para la digitalización y automatización de las operaciones administrativas de la agencia **Llanquihue Tour** en la Región de Los Lagos. Desarrollado como parte de la **Evaluación Final Transversal (EFT)** de la asignatura *Desarrollo Orientado a Objetos I*.

---

## 📋 Descripción del Proyecto

El sistema reemplaza los procesos manuales de la agencia mediante una estructura modular y escalable en Java. Permite gestionar de manera centralizada la información de clientes, guías turísticos, proveedores de alojamiento y el catálogo de paquetes turísticos de la zona.

---

## 🛠️ Tecnologías y Principios de POO Aplicados

- **Lenguaje**: Java 17+
- **IDE**: IntelliJ IDEA
- **Encapsulamiento**: Atributos privados con getters, setters y validaciones.
- **Herencia**: Jerarquía de clases con `Persona` como clase abstracta y las subclases `Cliente`, `GuiaTuristico` y `ProveedorAlojamiento`.
- **Composición**: Integración de las clases `Rut` y `Direccion` dentro de la entidad `Persona`.
- **Interfaces**: Definición del contrato `Registrable` para estandarizar comportamientos comunes.
- **Polimorfismo**: Uso de colecciones genéricas (`List<Registrable>`), sobreescritura de métodos (`@Override`) y validación de tipos mediante el operador `instanceof`.
- **Colecciones Avanzadas**: Implementación de `ArrayList` para listados dinámicos y `HashMap` para la gestión rápida de paquetes turísticos mediante clave-valor.
- **Manejo de Excepciones**: Validación de reglas de negocio con la excepción personalizada `RutInvalidoException`.
- **Persistencia de Datos**: Lectura y parseo de datos desde archivos externos formato `.txt` mediante `GestorArchivos`.

---

## 📂 Estructura del Proyecto

```text
src/
└── cl/
    └── duoc/
        └── llanquihuetour/
            ├── app/
            │   └── Main.java                     # Clase principal con flujo de ejecución
            ├── exception/
            │   └── RutInvalidoException.java     # Excepción personalizada
            ├── interfaces/
            │   └── Registrable.java              # Interfaz genérica
            ├── model/
            │   ├── Rut.java                      # Clase de composición (RUT)
            │   ├── Direccion.java                # Clase de composición (Dirección)
            │   ├── Persona.java                  # Clase base abstracta
            │   ├── Cliente.java                  # Subclase Cliente
            │   ├── GuiaTuristico.java            # Subclase Guía
            │   ├── ProveedorAlojamiento.java     # Subclase Proveedor
            │   └── PaqueteTuristico.java         # Entidad de paquetes turísticos
            └── utils/
                └── GestorArchivos.java           # Lector de datos externos .txt
data/
└── clientes.txt                                  # Fuente de datos de prueba