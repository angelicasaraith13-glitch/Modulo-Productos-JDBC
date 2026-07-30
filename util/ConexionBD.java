package com.sena.inventario.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de utilidad responsable de establecer y cerrar la conexión
 * con la base de datos MySQL mediante la API JDBC.
 *
 * Tal como se estudió en el componente formativo "Construcción de
 * aplicaciones con Java", la clase estática {@link DriverManager}
 * gestiona el driver JDBC disponible y, a través de su método
 * getConnection, crea una instancia de tipo {@link Connection} por
 * medio de la cual fluye el envío y la recepción de información
 * hacia y desde la base de datos destino.
 *
 * Estándares aplicados: constantes en MAYÚSCULAS_CON_GUION_BAJO,
 * paquete en minúsculas, métodos en camelCase.
 *
 * @author Angélica Saraith Herrera Osorio
 * @author Martha Leonor Osorio Gómez
 * @version 1.0 - Julio 2026
 */
public class ConexionBD {

    // -------------------- Parámetros de conexión --------------------
    /** Cadena de conexión: nombre del driver + protocolo + servidor:puerto + base de datos. */
    private static final String URL_CONEXION = "jdbc:mysql://localhost:3306/inventario_db";

    /** Credenciales del usuario de la base de datos destino. */
    private static final String USUARIO_BD = "root";
    private static final String CLAVE_BD = "";

    /** Nombre de la clase del driver JDBC de MySQL que será cargada en memoria. */
    private static final String DRIVER_JDBC = "com.mysql.cj.jdbc.Driver";

    /**
     * Establece y retorna una conexión activa con la base de datos.
     *
     * Primero se registra el driver con Class.forName para que sea
     * cargado en memoria y reconocido por el DriverManager; luego se
     * solicita la conexión entregando la cadena de conexión y las
     * credenciales de acceso.
     *
     * @return objeto {@link Connection} listo para ejecutar sentencias SQL,
     *         o {@code null} si la conexión no pudo establecerse.
     */
    public static Connection getConexion() {
        Connection conexion = null;
        try {
            // 1. Registro del driver JDBC (carga de la clase en memoria).
            Class.forName(DRIVER_JDBC);

            // 2. Solicitud de la conexión al DriverManager.
            conexion = DriverManager.getConnection(URL_CONEXION, USUARIO_BD, CLAVE_BD);

        } catch (ClassNotFoundException e) {
            System.err.println("[ERROR] No se encontró el driver JDBC: " + e.getMessage());
            System.err.println("        Verifique que mysql-connector-j se encuentre en la carpeta lib/.");
        } catch (SQLException e) {
            System.err.println("[ERROR] No fue posible conectar con la base de datos: " + e.getMessage());
        }
        return conexion;
    }

    /**
     * Cierra de forma segura la conexión recibida, liberando los
     * recursos tomados del servidor de base de datos.
     *
     * @param conexion conexión activa que se desea cerrar
     */
    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("[ERROR] No fue posible cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
