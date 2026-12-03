package com.sgiv.dao;

import com.sgiv.modelo.Categoria;
import com.sgiv.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {

    private static final String SQL_LISTAR =
            "SELECT codCategoria, nombreCategoria FROM categoria ORDER BY nombreCategoria";

    public List<Categoria> listar() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerInstancia().obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_LISTAR);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                categorias.add(new Categoria(
                        resultado.getInt("codCategoria"),
                        resultado.getString("nombreCategoria")));
            }
        }
        return categorias;
    }
}
