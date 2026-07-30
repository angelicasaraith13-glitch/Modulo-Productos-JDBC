[README.md](https://github.com/user-attachments/files/30553329/README.md)
# Módulo de Gestión de Productos · JDBC

**Evidencia GA7-220501096-AA2-EV01 · Codificación de módulos del software**
Programa Análisis y Desarrollo de Software (ADSO) · SENA · Julio 2026

**Aprendices:** Angélica Saraith Herrera Osorio · Martha Leonor Osorio Gómez
**Instructor:** Jhon Faiber Cerquera Sánchez · Ficha 3282766

---

## Descripción

Módulo del Sistema de Gestión de Inventario desarrollado en **Java** con
conexión a **MySQL** mediante la API **JDBC**. Implementa las cuatro
funcionalidades exigidas por la evidencia:

| Operación | Método del DAO | Sentencia SQL |
|---|---|---|
| Inserción | `insertarProducto()` | `INSERT` |
| Consulta | `consultarProductos()` / `consultarProductoPorId()` | `SELECT` |
| Actualización | `actualizarProducto()` | `UPDATE` |
| Eliminación | `eliminarProducto()` | `DELETE` |

## Estructura del proyecto

```
ModuloProductosJDBC/
├── basedatos/
│   └── inventario_db.sql          → script de creación de la BD y datos de prueba
├── lib/
│   └── LEEME_DRIVER.txt           → instrucciones para ubicar mysql-connector-j
├── src/
│   └── com/sena/inventario/
│       ├── Principal.java         → punto de entrada de la aplicación
│       ├── modelo/Producto.java   → entidad del dominio (POJO)
│       ├── util/ConexionBD.java   → conexión JDBC (DriverManager)
│       ├── dao/ProductoDAO.java   → operaciones CRUD (PreparedStatement)
│       └── vista/MenuConsola.java → menú e interacción con el usuario
├── .gitignore
└── README.md
```

## Requisitos

- JDK 17 o superior.
- MySQL Server 8.x en ejecución local (puerto 3306).
- MySQL Connector/J 8.x ubicado en `lib/` (ver `lib/LEEME_DRIVER.txt`).

## Puesta en marcha

1. **Crear la base de datos** ejecutando el script en MySQL:
   ```bash
   mysql -u root -p < basedatos/inventario_db.sql
   ```
2. **Ajustar credenciales** (si aplica) en `src/com/sena/inventario/util/ConexionBD.java`
   (constantes `USUARIO_BD` y `CLAVE_BD`).
3. **Compilar** desde la raíz del proyecto:
   ```bash
   # macOS / Linux
   javac -d bin -cp "lib/*" $(find src -name "*.java")

   # Windows (PowerShell)
   javac -d bin -cp "lib/*" (Get-ChildItem -Recurse src -Filter *.java).FullName
   ```
4. **Ejecutar**:
   ```bash
   # macOS / Linux
   java -cp "bin:lib/*" com.sena.inventario.Principal

   # Windows
   java -cp "bin;lib/*" com.sena.inventario.Principal
   ```

## Control de versiones

Proyecto versionado con **Git** y publicado en el repositorio del equipo:

```bash
git init
git branch -M main
git add .
git commit -m "Módulo de productos con JDBC: CRUD completo"
git remote add origin https://github.com/grupoguerreroherrera/Modulo-Productos-JDBC.git
git push -u origin main
```
