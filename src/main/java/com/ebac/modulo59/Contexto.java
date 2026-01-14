package com.ebac.modulo59;

import com.ebac.modulo59.dto.Direccion;
import com.ebac.modulo59.dto.Telefono;
import com.ebac.modulo59.dto.Usuario;
import com.ebac.modulo59.model.DireccionesModel;
import com.ebac.modulo59.model.TelefonoModel;
import com.ebac.modulo59.model.UsuarioModel;
import com.mysql.cj.util.StringInspector;

import java.sql.*;

public class Contexto {
    static Connection connection;

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/modulo59";
        String user = "root";
        String password = "ajua";

        MysqlConnection mysqlConnection = new MysqlConnection();
        connection = mysqlConnection.getConnection(url, user, password);

        MetodosCRUDUsers();
        MetodosCRUDTelefonos();
        MetodosCRUDDrecciones();
    }

    /**
     * Método para crear un usuario
     * @param nombre
     * @param edad
     * @return
     */
    private static Usuario CrearUser(String nombre, int edad){
        Usuario usuario=new Usuario();
        usuario.setNombre(nombre);
        usuario.setEdad(edad);
        return usuario;
    }

    /**
     * Método para crear una dirección que pertenece a un usuario por el ID
     * @param idUsuario
     * @param calle
     * @param numero
     * @param estado
     * @return
     */
    private static Direccion AddressUser(int idUsuario, String calle, int numero, String estado){
        Direccion direccion=new Direccion();
        direccion.setIdUsuario(idUsuario);
        direccion.setCalle(calle);
        direccion.setNumero(numero);
        direccion.setEstado(estado);
        return direccion;
    }

    /**
     * Método para crear un telefono perteneciente a un usuario por su ID
     * @param idUsuario
     * @param numero
     * @param tipo
     * @return
     */
    private static Telefono PhoneUser(int idUsuario, String numero, String tipo){
        Telefono telefono=new Telefono();
        telefono.setIdUsuario(idUsuario);
        telefono.setNumero(numero);
        telefono.setTipo(tipo);
        return telefono;
    }

    /**
     * Método para crear una visualización de alguna tabla almacenada en la DB por su nombre
     * @param nameTable
     * @throws SQLException
     */
    private static void VerTabla (String nameTable) throws SQLException {
        String sql="SELECT * FROM "+nameTable;
        Statement statement=connection.createStatement();
        ResultSet resultSet=statement.executeQuery(sql);
        ResultSetMetaData datos=resultSet.getMetaData();

        int numeroColumnas= datos.getColumnCount();
        int largo=18*numeroColumnas;
        String separador="_".repeat(largo);

        System.out.println(separador);
        for (int i = 1; i <= numeroColumnas; i++) {
            System.out.printf("%-" + 20 + "s",  datos.getColumnLabel(i).toUpperCase());
        }
        System.out.println("\n"+separador);

        while (resultSet.next()) {

            for (int i = 1; i <= numeroColumnas; i++) {

                Object valor = resultSet.getObject(i);
                if (valor!=null){
                    System.out.printf("%-" + 20 + "s", valor);
                }else {
                    System.out.printf("%-" + 20 + "s", "sin dato");
                }

            }

            System.out.print("\n");

        }
        System.out.println(separador);
    }

    public static int LastID(String tableName, String idname) throws SQLException {
        String sql="SELECT MAX(" + idname + ") FROM " + tableName;
        Statement statement=connection.createStatement();
        ResultSet resultSet= statement.executeQuery(sql);
        ResultSetMetaData datos= resultSet.getMetaData();

        if (resultSet.next()) {
            // 3. Obtenemos el valor de la columna 1
            return resultSet.getInt(1);
        }else {
            return 0;
        }
    }

    public static void MetodosCRUDUsers() throws SQLException {
        System.out.println("--------- Operaciones CRUD para USUARIOS ----------");
        VerTabla("usuarios");
        Usuario usuario= CrearUser("Antonelo",26);
        UsuarioModel usuarioModel=new UsuarioModel(connection);
        Usuario antonelo=usuarioModel.save(usuario);
        System.out.println("---- CREATE ----");
        System.out.println("Usuario Creado: \n"+antonelo);
        System.out.println("---- READ ------");
        int ID= LastID("usuarios","idUsuario");
        Usuario readUser=usuarioModel.getById(ID);
        System.out.println("Usuario Leido: \n"+readUser);
        System.out.println("---- UPDATE ----");
        usuarioModel.updateById(readUser);
        System.out.println("Usuario actualizado: \n"+readUser);
        System.out.println("---- DELETE ----");
        usuarioModel.deleteById(ID);
        System.out.println("Se elimninó un usuario con ID " + ID);
        VerTabla("usuarios");
    }

    public static void MetodosCRUDTelefonos() throws SQLException {
        System.out.println("--------- Operaciones CRUD para TELÉFONOS ----------");
        VerTabla("telefonos");
        Telefono telefono=PhoneUser(3,"+52 456-1563-1515","oficina");
        TelefonoModel telefonoModel=new TelefonoModel(connection);
        System.out.println("---- CREATE ----");
        Telefono telefono3=telefonoModel.save(telefono);
        System.out.println("Teléfono Creado: \n"+telefono3);
        System.out.println("---- READ ------");
        int ID= LastID("telefonos","idTelefono");
        Telefono readTelefono=telefonoModel.getById(ID);
        System.out.println("Teléfono Leido: \n"+readTelefono);
        System.out.println("---- UPDATE ----");
        telefonoModel.updateById(readTelefono);
        System.out.println("Teléfono actualizado: \n"+readTelefono);
        System.out.println("---- DELETE ----");
        telefonoModel.deleteById(ID);
        System.out.println("Se elimninó un teléfono con ID " + ID);
        VerTabla("telefonos");
    }

    public static void MetodosCRUDDrecciones() throws SQLException {
        System.out.println("--------- Operaciones CRUD para DIRECCIONES ----------");
        VerTabla("direcciones");
        Direccion direccion=AddressUser(3,"AV. Juanencio", 500, "Oaxaca");
        DireccionesModel direccionesModel=new DireccionesModel(connection);
        System.out.println("---- CREATE ----");
        Direccion direccion7=direccionesModel.save(direccion);
        System.out.println("Dirección Creada: \n"+direccion7);
        System.out.println("---- READ ------");
        int ID= LastID("direcciones","idDireccion");
        Direccion readDireccion=direccionesModel.getById(ID);
        System.out.println("Dirección Leida: \n"+readDireccion);
        System.out.println("---- UPDATE ----");
        direccionesModel.updateById(readDireccion);
        System.out.println("Dirección actualizada: \n"+readDireccion);
        System.out.println("---- DELETE ----");
        direccionesModel.deleteById(ID);
        System.out.println("Se elimninó una dirección con ID " + ID);
        VerTabla("direcciones");
    }

}
