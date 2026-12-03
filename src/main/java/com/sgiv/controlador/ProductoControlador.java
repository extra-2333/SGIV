package com.sgiv.controlador;

import com.sgiv.dao.CategoriaDAO;
import com.sgiv.dao.ProductoDAO;
import com.sgiv.modelo.Categoria;
import com.sgiv.modelo.Producto;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class ProductoControlador {

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final CategoriaDAO categoriaDAO = new CategoriaDAO();

    public List<Categoria> listarCategorias() throws SQLException {
        return categoriaDAO.listar();
    }

    public List<Producto> consultarProductos(String texto) throws SQLException {
        return productoDAO.consultar(texto == null ? "" : texto);
    }

    public void registrarProducto(Producto producto, String precioTexto) throws SQLException {
        prepararProducto(producto, precioTexto);
        productoDAO.insertar(producto);
    }

    public void actualizarProducto(Producto producto, String precioTexto) throws SQLException {
        if (producto.getCodProducto() == 0) {
            throw new IllegalArgumentException("Seleccione un producto de la tabla");
        }
        prepararProducto(producto, precioTexto);
        productoDAO.actualizar(producto);
    }

    public void eliminarProducto(Producto producto) throws SQLException {
        if (producto.getCodProducto() == 0) {
            throw new IllegalArgumentException("Seleccione un producto de la tabla");
        }
        productoDAO.eliminar(producto.getCodProducto());
    }

    private void prepararProducto(Producto producto, String precioTexto) {
        String nombre = producto.getNombreProducto() == null ? "" : producto.getNombreProducto().trim();
        if (nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (producto.getCategoria() == null) {
            throw new IllegalArgumentException("Seleccione una categoría");
        }
        producto.setNombreProducto(nombre);
        producto.setPrecioProducto(convertirPrecio(precioTexto));
        producto.setDescripcion(producto.getDescripcion() == null ? "" : producto.getDescripcion().trim());
    }

    private BigDecimal convertirPrecio(String texto) {
        try {
            BigDecimal precio = new BigDecimal(texto.trim().replace(",", "."));
            if (precio.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("El precio no puede ser negativo");
            }
            return precio;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El precio debe ser un número válido");
        }
    }
}
