package com.sena.inventario.vista;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.sena.inventario.dao.ProductoDAO;
import com.sena.inventario.modelo.Producto;

/**
 * Capa de vista del módulo: presenta el menú de opciones en consola,
 * captura y valida los datos digitados por el usuario e invoca las
 * operaciones CRUD expuestas por la capa DAO.
 *
 * Corresponde a las historias de usuario del módulo de gestión de
 * productos: registrar, listar, actualizar y eliminar productos del
 * inventario.
 *
 * @author Angélica Saraith Herrera Osorio
 * @author Martha Leonor Osorio Gómez
 * @version 1.0 - Julio 2026
 */
public class MenuConsola {

    private static final String LINEA_SEPARADORA =
            "======================================================================";

    private final Scanner lector = new Scanner(System.in);
    private final ProductoDAO productoDAO = new ProductoDAO();

    /**
     * Punto de entrada de la vista: muestra el menú principal de forma
     * cíclica hasta que el usuario seleccione la opción de salida.
     */
    public void iniciar() {
        int opcionSeleccionada = 0;

        do {
            mostrarMenuPrincipal();
            opcionSeleccionada = leerEntero("Seleccione una opción: ");

            switch (opcionSeleccionada) {
                case 1 -> registrarProducto();
                case 2 -> listarProductos();
                case 3 -> consultarPorIdentificador();
                case 4 -> actualizarProducto();
                case 5 -> eliminarProducto();
                case 6 -> System.out.println("\nGracias por utilizar el módulo. ¡Hasta pronto!\n");
                default -> System.out.println("\n[AVISO] Opción no válida, intente nuevamente.\n");
            }
        } while (opcionSeleccionada != 6);
    }

    // ------------------------- Menú principal -------------------------

    private void mostrarMenuPrincipal() {
        System.out.println(LINEA_SEPARADORA);
        System.out.println("   SISTEMA DE GESTIÓN DE INVENTARIO  ·  MÓDULO DE PRODUCTOS (JDBC)");
        System.out.println(LINEA_SEPARADORA);
        System.out.println("   1. Registrar producto            (INSERT)");
        System.out.println("   2. Listar todos los productos    (SELECT)");
        System.out.println("   3. Consultar producto por ID     (SELECT ... WHERE)");
        System.out.println("   4. Actualizar producto           (UPDATE)");
        System.out.println("   5. Eliminar producto             (DELETE)");
        System.out.println("   6. Salir");
        System.out.println(LINEA_SEPARADORA);
    }

    // ----------------------- Opciones del menú ------------------------

    /** Opción 1: captura los datos y solicita la inserción al DAO. */
    private void registrarProducto() {
        System.out.println("\n--- REGISTRAR PRODUCTO ---");
        String nombre = leerTexto("Nombre del producto: ");
        String descripcion = leerTexto("Descripción: ");
        String categoria = leerTexto("Categoría: ");
        double precio = leerDecimal("Precio unitario: ");
        int stock = leerEntero("Cantidad en stock: ");

        Producto nuevoProducto = new Producto(nombre, descripcion, categoria, precio, stock);

        if (productoDAO.insertarProducto(nuevoProducto)) {
            System.out.println("[ÉXITO] Producto registrado correctamente.\n");
        } else {
            System.out.println("[ERROR] El producto no pudo ser registrado.\n");
        }
    }

    /** Opción 2: lista en formato de tabla todos los registros. */
    private void listarProductos() {
        System.out.println("\n--- LISTADO DE PRODUCTOS ---");
        List<Producto> listaProductos = productoDAO.consultarProductos();

        if (listaProductos.isEmpty()) {
            System.out.println("[AVISO] No existen productos registrados.\n");
            return;
        }

        System.out.println("| ID   | Nombre                 | Categoría      | Precio        | Stock  |");
        System.out.println("|------|------------------------|----------------|---------------|--------|");
        listaProductos.forEach(System.out::println);
        System.out.println("Total de registros: " + listaProductos.size() + "\n");
    }

    /** Opción 3: consulta un registro puntual por su identificador. */
    private void consultarPorIdentificador() {
        System.out.println("\n--- CONSULTAR PRODUCTO POR ID ---");
        int idProducto = leerEntero("Identificador del producto: ");
        Producto producto = productoDAO.consultarProductoPorId(idProducto);

        if (producto != null) {
            System.out.println("Producto encontrado:");
            System.out.println("  ID:          " + producto.getIdProducto());
            System.out.println("  Nombre:      " + producto.getNombreProducto());
            System.out.println("  Descripción: " + producto.getDescripcionProducto());
            System.out.println("  Categoría:   " + producto.getCategoriaProducto());
            System.out.println("  Precio:      $" + producto.getPrecioUnitario());
            System.out.println("  Stock:       " + producto.getCantidadStock() + "\n");
        } else {
            System.out.println("[AVISO] No existe un producto con el identificador digitado.\n");
        }
    }

    /** Opción 4: verifica la existencia del registro y solicita los nuevos datos. */
    private void actualizarProducto() {
        System.out.println("\n--- ACTUALIZAR PRODUCTO ---");
        int idProducto = leerEntero("Identificador del producto a actualizar: ");
        Producto productoActual = productoDAO.consultarProductoPorId(idProducto);

        if (productoActual == null) {
            System.out.println("[AVISO] No existe un producto con ese identificador.\n");
            return;
        }

        System.out.println("Digite la nueva información del producto:");
        productoActual.setNombreProducto(leerTexto("Nuevo nombre: "));
        productoActual.setDescripcionProducto(leerTexto("Nueva descripción: "));
        productoActual.setCategoriaProducto(leerTexto("Nueva categoría: "));
        productoActual.setPrecioUnitario(leerDecimal("Nuevo precio unitario: "));
        productoActual.setCantidadStock(leerEntero("Nueva cantidad en stock: "));

        if (productoDAO.actualizarProducto(productoActual)) {
            System.out.println("[ÉXITO] Producto actualizado correctamente.\n");
        } else {
            System.out.println("[ERROR] El producto no pudo ser actualizado.\n");
        }
    }

    /** Opción 5: solicita confirmación antes de eliminar el registro. */
    private void eliminarProducto() {
        System.out.println("\n--- ELIMINAR PRODUCTO ---");
        int idProducto = leerEntero("Identificador del producto a eliminar: ");
        String confirmacion = leerTexto("¿Confirma la eliminación? (S/N): ");

        if (!confirmacion.equalsIgnoreCase("S")) {
            System.out.println("[AVISO] Operación cancelada por el usuario.\n");
            return;
        }

        if (productoDAO.eliminarProducto(idProducto)) {
            System.out.println("[ÉXITO] Producto eliminado correctamente.\n");
        } else {
            System.out.println("[AVISO] No existe un producto con ese identificador.\n");
        }
    }

    // ------------------- Lectura validada de datos --------------------

    /** Lee un texto no vacío desde la consola. */
    private String leerTexto(String mensaje) {
        String textoDigitado;
        do {
            System.out.print(mensaje);
            textoDigitado = lector.nextLine().trim();
            if (textoDigitado.isEmpty()) {
                System.out.println("[AVISO] El campo no puede estar vacío.");
            }
        } while (textoDigitado.isEmpty());
        return textoDigitado;
    }

    /** Lee un número entero, controlando entradas no numéricas. */
    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valorEntero = lector.nextInt();
                lector.nextLine(); // Limpia el salto de línea pendiente.
                return valorEntero;
            } catch (InputMismatchException e) {
                System.out.println("[AVISO] Debe digitar un número entero válido.");
                lector.nextLine();
            }
        }
    }

    /** Lee un número decimal, controlando entradas no numéricas. */
    private double leerDecimal(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valorDecimal = lector.nextDouble();
                lector.nextLine();
                return valorDecimal;
            } catch (InputMismatchException e) {
                System.out.println("[AVISO] Debe digitar un valor numérico válido.");
                lector.nextLine();
            }
        }
    }
}
