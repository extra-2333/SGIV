# SGIV - Módulo de Gestión de Productos

Evidencia GA7-220501096-AA2-EV01. Codificación del módulo de productos del SGIV (RF01, CU01, HU01) en Java 17 y JavaFX 17, conectado a MySQL por medio de JDBC.

## Base en los artefactos previos

- Diagrama de clases y modelo lógico: clases `Producto` y `Categoria`, con los mismos atributos del diagrama (`codProducto`, `nombreProducto`, `descripcion`, `precioProducto`, `estadoProducto`, `codCategoria`).
- Caso de uso CU01 e historia de usuario HU01: registrar, consultar y modificar productos, con validación de datos.
- Prototipos: ventana con la misma paleta de colores y la misma distribución del sistema.

## CRUD

| Operación | Botón o acción | Método |
|---|---|---|
| Crear | Registrar | `ProductoDAO.insertar` |
| Leer | Tabla y buscador por nombre | `ProductoDAO.consultar` |
| Actualizar | Actualizar | `ProductoDAO.actualizar` |
| Eliminar | Eliminar | `ProductoDAO.eliminar` |

## Paquetes

| Paquete | Clases |
|---|---|
| `com.sgiv.util` | `ConexionBD` |
| `com.sgiv.modelo` | `Producto`, `Categoria` |
| `com.sgiv.dao` | `ProductoDAO`, `CategoriaDAO` |
| `com.sgiv.controlador` | `ProductoControlador` |
| `com.sgiv.vista` | `VentanaProductos` |

## Estándares de codificación

- Paquetes en minúscula, clases en PascalCase, métodos y variables en camelCase, constantes en MAYUSCULAS_CON_GUION_BAJO.
- Métodos con verbos: `insertar`, `consultar`, `actualizar`, `eliminar`.
- Tablas y columnas con los nombres del modelo lógico.

## Cómo ejecutarlo en NetBeans

1. Ejecutar `database/sgiv.sql` en MySQL Workbench.
2. Abrir el proyecto con *File > Open Project*.
3. Escribir la clave de MySQL en `src/main/resources/db.properties`.
4. Clic derecho en el proyecto > *Properties* > *Actions* > *Run project* y escribir `javafx:run` en *Execute Goals*.
5. Pulsar *Run Project*.
