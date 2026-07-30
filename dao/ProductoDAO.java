package com.sena.inventario.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.sena.inventario.modelo.Producto;
import com.sena.inventario.util.ConexionBD;

/**
 * Clase de acceso a datos (DAO - Data Access Object) que implementa
 * las cuatro funcionalidades exigidas por la evidencia sobre la
 * tabla <b>productos</b>: inserción, consulta, actualización y
 * eliminación (CRUD).
 *
 * Se emplea {@link PreparedStatement} como buena práctica de
 * codificación: las sentencias SQL se parametrizan con el símbolo
 * "?", lo que evita la concatenación de cadenas y protege el módulo
 * frente a inyección SQL. Los resultados de las consultas se
 * recorren con un {@link ResultSet}, cuyo método next() desplaza el
 * cursor una posición y retorna un valor booleano que indica si
 * existe una fila válida, tal como se explica en el componente
 * formativo "Construcción de aplicaciones con Java".
 *
 * @author Angélica Saraith Herrera Osorio
 * @author Martha Leonor Osorio Gómez
 * @version 1.0 - Julio 2026
 */
public class ProductoDAO {

    // ------------------- Sentencias SQL parametrizadas -------------------
    private static final String SQL_INSERTAR =
            "INSERT INTO productos (nombre_producto, descripcion_producto, "
          + "categoria_producto, precio_unitario, cantidad_stock) VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_CONSULTAR_TODOS =
            "SELECT id_producto, nombre_producto, descripcion_producto, "
          + "categoria_producto, precio_unitario, cantidad_stock "
          + "FROM productos ORDER BY id_producto";

    private static final String SQL_CONSULTAR_POR_ID =
            "SELECT id_producto, nombre_producto, descripcion_producto, "
          + "categoria_producto, precio_unitario, cantidad_stock "
          + "FROM productos WHERE id_producto = ?";

    private static final String SQL_ACTUALIZAR =
            "UPDATE productos SET nombre_producto = ?, descripcion_producto = ?, "
          + "categoria_producto = ?, precio_unitario = ?, cantidad_stock = ? "
          + "WHERE id_producto = ?";

    private static final String SQL_ELIMINAR =
            "DELETE FROM productos WHERE id_producto = ?";

    // =====================================================================
    //  C  -  CREATE  (Inserción)
    // =====================================================================

    /**
     * Inserta un nuevo producto en la base de datos.
     *
     * @param producto objeto con la información capturada en la vista
     * @return {@code true} si el registro fue insertado correctamente
     */
    public boolean insertarProducto(Producto producto) {
        boolean insercionExitosa = false;
        Connection conexion = ConexionBD.getConexion();

        if (conexion == null) {
            return false;
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(SQL_INSERTAR)) {
            // Asignación de parámetros en el mismo orden de los signos "?".
            sentencia.setString(1, producto.getNombreProducto());
            sentencia.setString(2, producto.getDescripcionProducto());
            sentencia.setString(3, producto.getCategoriaProducto());
            sentencia.setDouble(4, producto.getPrecioUnitario());
            sentencia.setInt(5, producto.getCantidadStock());

            // executeUpdate retorna el número de filas afectadas (tipo int).
            int filasAfectadas = sentencia.executeUpdate();
            insercionExitosa = filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("[ERROR] Falló la inserción del producto: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return insercionExitosa;
    }

    // =====================================================================
    //  R  -  READ  (Consulta)
    // =====================================================================

    /**
     * Consulta la totalidad de los productos registrados.
     *
     * @return lista de objetos {@link Producto}; vacía si no hay registros
     */
    public List<Producto> consultarProductos() {
        List<Producto> listaProductos = new ArrayList<>();
        Connection conexion = ConexionBD.getConexion();

        if (conexion == null) {
            return listaProductos;
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR_TODOS);
             ResultSet resultado = sentencia.executeQuery()) {

            // El cursor del ResultSet avanza fila a fila con next().
            while (resultado.next()) {
                Producto producto = new Producto(
                        resultado.getInt("id_producto"),
                        resultado.getString("nombre_producto"),
                        resultado.getString("descripcion_producto"),
                        resultado.getString("categoria_producto"),
                        resultado.getDouble("precio_unitario"),
                        resultado.getInt("cantidad_stock"));
                listaProductos.add(producto);
            }

        } catch (SQLException e) {
            System.err.println("[ERROR] Falló la consulta de productos: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return listaProductos;
    }

    /**
     * Consulta un producto específico a partir de su identificador.
     *
     * @param idProducto identificador único del producto
     * @return el producto encontrado o {@code null} si no existe
     */
    public Producto consultarProductoPorId(int idProducto) {
        Producto producto = null;
        Connection conexion = ConexionBD.getConexion();

        if (conexion == null) {
            return null;
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR_POR_ID)) {
            sentencia.setInt(1, idProducto);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    producto = new Producto(
                            resultado.getInt("id_producto"),
                            resultado.getString("nombre_producto"),
                            resultado.getString("descripcion_producto"),
                            resultado.getString("categoria_producto"),
                            resultado.getDouble("precio_unitario"),
                            resultado.getInt("cantidad_stock"));
                }
            }

        } catch (SQLException e) {
            System.err.println("[ERROR] Falló la consulta por identificador: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return producto;
    }

    // =====================================================================
    //  U  -  UPDATE  (Actualización)
    // =====================================================================

    /**
     * Actualiza la información de un producto existente.
     *
     * @param producto objeto con el identificador y los nuevos datos
     * @return {@code true} si el registro fue actualizado correctamente
     */
    public boolean actualizarProducto(Producto producto) {
        boolean actualizacionExitosa = false;
        Connection conexion = ConexionBD.getConexion();

        if (conexion == null) {
            return false;
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {
            sentencia.setString(1, producto.getNombreProducto());
            sentencia.setString(2, producto.getDescripcionProducto());
            sentencia.setString(3, producto.getCategoriaProducto());
            sentencia.setDouble(4, producto.getPrecioUnitario());
            sentencia.setInt(5, producto.getCantidadStock());
            sentencia.setInt(6, producto.getIdProducto());

            int filasAfectadas = sentencia.executeUpdate();
            actualizacionExitosa = filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("[ERROR] Falló la actualización del producto: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return actualizacionExitosa;
    }

    // =====================================================================
    //  D  -  DELETE  (Eliminación)
    // =====================================================================

    /**
     * Elimina un producto de la base de datos a partir de su identificador.
     *
     * @param idProducto identificador único del producto a eliminar
     * @return {@code true} si el registro fue eliminado correctamente
     */
    public boolean eliminarProducto(int idProducto) {
        boolean eliminacionExitosa = false;
        Connection conexion = ConexionBD.getConexion();

        if (conexion == null) {
            return false;
        }

        try (PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {
            sentencia.setInt(1, idProducto);

            int filasAfectadas = sentencia.executeUpdate();
            eliminacionExitosa = filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("[ERROR] Falló la eliminación del producto: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return eliminacionExitosa;
    }
}
