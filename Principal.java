package com.sena.inventario;

import com.sena.inventario.vista.MenuConsola;

/**
 * Clase principal del módulo de gestión de productos.
 * Punto de entrada de la aplicación: delega el control a la capa de
 * vista, la cual orquesta las operaciones CRUD sobre la base de datos.
 *
 * @author Angélica Saraith Herrera Osorio
 * @author Martha Leonor Osorio Gómez
 * @version 1.0 - Julio 2026
 */
public class Principal {

    public static void main(String[] args) {
        MenuConsola menuConsola = new MenuConsola();
        menuConsola.iniciar();
    }
}
