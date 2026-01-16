package com.ebac.modulo59;

import com.ebac.modulo59.dto.Direccion;
import com.ebac.modulo59.dto.Telefono;
import com.ebac.modulo59.dto.Usuario;
import com.ebac.modulo59.model.DireccionModel;
import com.ebac.modulo59.model.TelefonoModel;
import com.ebac.modulo59.model.UsuarioModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import java.lang.invoke.TypeDescriptor;
import java.sql.SQLException;
import java.util.List;

public class Contexto {
    private static EntityManager entityManager;

    public static void main(String[] args) throws SQLException {
        EntityManagerFactory entityManagerFactory=
                Persistence.createEntityManagerFactory("conectionMySQL");
        entityManager= entityManagerFactory.createEntityManager();

        MetodosCRUDUsers();
        MetodosCRUDAdress();
        MetodosCRUDPhone();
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

    private static <T> void VerTabla(String tableName, Class<T> objeto ){
        //---------Metodo 1-------------
        CriteriaBuilder cb= entityManager.getCriteriaBuilder();
        CriteriaQuery<T> cq=cb.createQuery(objeto);

        Root<T> rootEntry= cq.from(objeto);
        CriteriaQuery<T> select= cq.select(rootEntry);

        TypedQuery<T> query=entityManager.createQuery(select);

        List<T> tabla;
        tabla=query.getResultList();

        //---------Metodo 2-------------
//            String SQLquery="SELECT * FROM " + tableName;
//            tabla = entityManager.createNativeQuery(SQLquery, objeto).getResultList();

        for (T elemento:tabla) {
            System.out.println(elemento.toString());
        }
    }

    private static int IDMax(String idName, String tableName) {
        String SQLquery = "SELECT MAX(" + idName + ") FROM " + tableName;

        Object resultado = entityManager.createNativeQuery(SQLquery).getSingleResult();

        if (resultado == null) {
            return 0;
        }
        return ((Number) resultado).intValue();
    }


    public static void MetodosCRUDUsers() {
        System.out.println("--------- Operaciones CRUD para USUARIOS ----------");
        VerTabla("usuarios", Usuario.class);
        Usuario usuario= CrearUser("Nuevo",26);
        UsuarioModel usuarioModel=new UsuarioModel(entityManager);
        System.out.println("---- CREATE ----");
        usuarioModel.save(usuario);
        VerTabla("usuarios", Usuario.class);
        System.out.println("---- READ ------");
        int ID= IDMax("idUsuario","usuarios");
        Usuario readUser=usuarioModel.getById(ID);
        System.out.println("Usuario Leido: \n"+readUser);
        System.out.println("---- UPDATE ----");
        readUser.setNombre("Nuevo 2");
        usuarioModel.update(readUser);
        System.out.println("Usuario actualizado: \n"+readUser);
        System.out.println("---- DELETE ----");
        usuarioModel.delete(readUser);
        System.out.println("Se elimninó un usuario con ID " + ID);
        VerTabla("usuarios", Usuario.class);
    }

    public static void MetodosCRUDAdress() {
        System.out.println("--------- Operaciones CRUD para DIRECCIONES ----------");
        VerTabla("direcciones", Direccion.class);
        Direccion direccion= AddressUser(5,"alejandría",300,"Sabe");
        DireccionModel direccionModel=new DireccionModel(entityManager);
        System.out.println("---- CREATE ----");
        direccionModel.save(direccion);
        VerTabla("direcciones", Direccion.class);
        System.out.println("---- READ ------");
        int ID= IDMax("idDireccion","direcciones");
        Direccion readAddress=direccionModel.getById(ID);
        System.out.println("Dirección Leido: \n"+readAddress);
        System.out.println("---- UPDATE ----");
        readAddress.setEstado("ya sabe");
        direccionModel.update(readAddress);
        System.out.println("Dirección actualizado: \n"+readAddress);
        System.out.println("---- DELETE ----");
        direccionModel.delete(readAddress);
        System.out.println("Se elimninó una dirección con ID " + ID);
        VerTabla("direcciones", Direccion.class);
    }

    public static void MetodosCRUDPhone() {
        System.out.println("--------- Operaciones CRUD para TELEFONOS ----------");
        VerTabla("telefonos", Telefono.class);
        Telefono telefono= PhoneUser(5,"+52 236-256-1266","Casita");
        TelefonoModel telefonoModel=new TelefonoModel(entityManager);
        System.out.println("---- CREATE ----");
        telefonoModel.save(telefono);
        VerTabla("telefonos", Telefono.class);
        System.out.println("---- READ ------");
        int ID= IDMax("idTelefono","telefonos");
        Telefono readPhone=telefonoModel.getById(ID);
        System.out.println("Teléfono Leido: \n"+readPhone);
        System.out.println("---- UPDATE ----");
        readPhone.setTipo("Ajua");
        telefonoModel.update(readPhone);
        System.out.println("Teléfono actualizado: \n"+readPhone);
        System.out.println("---- DELETE ----");
        telefonoModel.delete(readPhone);
        System.out.println("Se elimninó un teléfono con ID " + ID);
        VerTabla("telefonos", Telefono.class);
    }

}
