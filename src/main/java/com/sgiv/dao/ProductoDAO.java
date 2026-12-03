package com.sgiv.dao;

import com.sgiv.modelo.Categoria;
import com.sgiv.modelo.Producto;
import com.sgiv.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    private static final String SQL_INSERTAR =
            "INSERT INTO producto (nombreProducto, descripcion, precioProducto, estadoProducto, codCategoria) "
                    + "VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_CONSULTAR =
            "SELECT p.codProducto, p.nombreProducto, p.descripcion, p.precioProducto, p.estadoProducto, "
                    + "c.codCategoria, c.nombreCategoria "
                    + "FROM producto p INNER JOIN categoria c ON c.codCategoria = p.codCategoria "
                    + "WHERE p.nombreProducto LIKE ? ORDER BY p.nombreProducto";

    private static final String SQL_ACTUALIZAR =
            "UPDATE producto SET nombreProducto = ?, descripcion = ?, precioProducto = ?, "
                    + "estadoProducto = ?, codCategoria = ? WHERE codProducto = ?";

    private static final String SQL_ELIMINAR = "DELETE FROM producto WHERE codProducto = ?";

    public boolean insertar(Producto producto) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerInstancia().obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_INSERTAR)) {
            sentencia.setString(1, producto.getNombreProducto());
            sentencia.setString(2, producto.getDescripcion());
            sentencia.setBigDecimal(3, producto.getPrecioProducto());
            sentencia.setBoolean(4, producto.isEstadoProducto());
            sentencia.setInt(5, producto.getCategoria().getCodCategoria());
            return sentencia.executeUpdate() > 0;
        }
    }

    public List<Producto> consultar(String texto) throws SQLException {
        List<Producto> productos = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerInstancia().obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR)) {
            sentencia.setString(1, "%" + texto.trim() + "%");
            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    Producto producto = new Producto();
                    producto.setCodProducto(resultado.getInt("codProducto"));
                    producto.setNombreProducto(resultado.getString("nombreProducto"));
                    producto.setDescripcion(resultado.getString("descripcion"));
                    producto.setPrecioProducto(resultado.getBigDecimal("precioProducto"));
                    producto.setEstadoProducto(resultado.getBoolean("estadoProducto"));
                    producto.setCategoria(new Categoria(
                            resultado.getInt("codCategoria"),
                            resultado.getString("nombreCategoria")));
                    productos.add(producto);
                }
            }
        }
        return productos;
    }

    public boolean actualizar(Producto producto) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerInstancia().obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {
            sentencia.setString(1, producto.getNombreProducto());
            sentencia.setString(2, producto.getDescripcion());
            sentencia.setBigDecimal(3, producto.getPrecioProducto());
            sentencia.setBoolean(4, producto.isEstadoProducto());
            sentencia.setInt(5, producto.getCategoria().getCodCategoria());
            sentencia.setInt(6, producto.getCodProducto());
            return sentencia.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int codProducto) throws SQLException {
        try (Connection conexion = ConexionBD.obtenerInstancia().obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {
            sentencia.setInt(1, codProducto);
            return sentencia.executeUpdate() > 0;
        }
    }
}
