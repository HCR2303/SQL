package com.ebac.modulo59.model;

import com.ebac.modulo59.dto.Telefono;
import com.ebac.modulo59.dto.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TelefonoModel implements OperacionesCRUD<Telefono>{

    private final Connection connection;

    public TelefonoModel(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Telefono save(Telefono telefono) throws SQLException {
        String sql="INSERT INTO telefonos (idUsuario, numero, tipo) VALUES (?, ?, ?)";
        PreparedStatement statement=connection.prepareStatement(sql);
        statement.setInt(1, telefono.getIdUsuario());
        statement.setString(2,telefono.getNumero());
        statement.setString(3,telefono.getTipo());

        int elementos=statement.executeUpdate();
        if (elementos==1) return telefono;
        throw new SQLException("Error al guardar");
    }

    @Override
    public Telefono updateById(Telefono telefono) throws SQLException {
        String sql="UPDATE telefonos SET idUsuario = ?, numero = ?, tipo = ? WHERE idTelefono = ?";
        PreparedStatement statement=connection.prepareStatement(sql);
        statement.setInt(1, telefono.getIdUsuario());
        statement.setString(2,telefono.getNumero());
        statement.setString(3,telefono.getTipo());
        statement.setInt(4, telefono.getIdTelefono());

        int elementos=statement.executeUpdate();
        if (elementos==1) return telefono;
        throw new SQLException("Error al actualizar");
    }

    @Override
    public int deleteById(int id) throws SQLException {
        String sql="DELETE FROM telefonos WHERE idTelefono = ?";
        PreparedStatement statement=connection.prepareStatement(sql);
        statement.setInt(1, id);

        return statement.executeUpdate();
    }

    @Override
    public Telefono getById(int id) throws SQLException {
        String sql="SELECT * FROM telefonos WHERE idTelefono = ?";
        PreparedStatement statement=connection.prepareStatement(sql);
        statement.setInt(1,id);
        ResultSet resultSet=statement.executeQuery();
        Telefono telefono=new Telefono();
        while (resultSet.next()){
            telefono.setIdTelefono(resultSet.getInt("idTelefono"));
            telefono.setIdUsuario(resultSet.getInt("idUsuario"));
            telefono.setNumero(resultSet.getString("numero"));
            telefono.setTipo(resultSet.getString("tipo"));
        }
        return telefono;
    }

}
