package com.sena.inventario.modelo;

/**
 * Clase de modelo (POJO) que representa la entidad Producto del
 * Sistema de Gestión de Inventario. Corresponde a la tabla
 * <b>productos</b> de la base de datos <b>inventario_db</b> y se
 * deriva del diagrama de clases definido en la fase de diseño.
 *
 * Estándares aplicados: clase en PascalCase, atributos y métodos en
 * camelCase, encapsulamiento mediante modificadores private y
 * métodos de acceso (getters y setters).
 *
 * @author Angélica Saraith Herrera Osorio
 * @author Martha Leonor Osorio Gómez
 * @version 1.0 - Julio 2026
 */
public class Producto {

    // ------------------------- Atributos -------------------------
    private int idProducto;
    private String nombreProducto;
    private String descripcionProducto;
    private String categoriaProducto;
    private double precioUnitario;
    private int cantidadStock;

    // ----------------------- Constructores -----------------------

    /** Constructor vacío requerido para instanciar y poblar el objeto por pasos. */
    public Producto() {
    }

    /**
     * Constructor utilizado al registrar un producto nuevo
     * (el identificador lo asigna la base de datos con AUTO_INCREMENT).
     *
     * @param nombreProducto      nombre comercial del producto
     * @param descripcionProducto descripción breve del producto
     * @param categoriaProducto   categoría a la que pertenece
     * @param precioUnitario      precio unitario de venta
     * @param cantidadStock       unidades disponibles en inventario
     */
    public Producto(String nombreProducto, String descripcionProducto,
                    String categoriaProducto, double precioUnitario, int cantidadStock) {
        this.nombreProducto = nombreProducto;
        this.descripcionProducto = descripcionProducto;
        this.categoriaProducto = categoriaProducto;
        this.precioUnitario = precioUnitario;
        this.cantidadStock = cantidadStock;
    }

    /**
     * Constructor completo utilizado al consultar registros existentes.
     *
     * @param idProducto identificador único asignado por la base de datos
     */
    public Producto(int idProducto, String nombreProducto, String descripcionProducto,
                    String categoriaProducto, double precioUnitario, int cantidadStock) {
        this(nombreProducto, descripcionProducto, categoriaProducto, precioUnitario, cantidadStock);
        this.idProducto = idProducto;
    }

    // -------------------- Métodos de acceso ----------------------

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public String getDescripcionProducto() {
        return descripcionProducto;
    }

    public void setDescripcionProducto(String descripcionProducto) {
        this.descripcionProducto = descripcionProducto;
    }

    public String getCategoriaProducto() {
        return categoriaProducto;
    }

    public void setCategoriaProducto(String categoriaProducto) {
        this.categoriaProducto = categoriaProducto;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    // ------------------------- Utilidades ------------------------

    /**
     * Representación en texto del producto, empleada por la capa de
     * vista para mostrar los registros en formato de tabla.
     */
    @Override
    public String toString() {
        return String.format("| %-4d | %-22s | %-14s | $%,12.0f | %6d |",
                idProducto, nombreProducto, categoriaProducto, precioUnitario, cantidadStock);
    }
}
