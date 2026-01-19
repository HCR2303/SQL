package com.ebac.modulo60Mongo;

import com.ebac.modulo60Mongo.model.DireccionModel;
import com.ebac.modulo60Mongo.model.TelefonoModel;
import com.ebac.modulo60Mongo.model.UsuarioModel;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;
import java.sql.SQLException;
import java.util.Optional;

public class Contexto {
    private static MongoDatabase database;
    public static void main(String[] args) throws SQLException {
        String url = "mongodb://HCR:ajua@localhost:27017/modulo60?authSource=admin";
        MongoClient mongoClient= MongoClients.create(url);
        database= mongoClient.getDatabase("modulo58");


        UserMethods(database);
        PhoneMethods(database);
        AddressMethods(database);

    }


    public static void UserMethods(MongoDatabase database){
        UsuarioModel usuarioModel=new UsuarioModel(database);
        System.out.println("------- USUARIOS -------");
        System.out.println("Datos iniciales---------->");
        usuarioModel.get();
        Document addedUser=new Document("nombre","Marcus").append("edad",35);
        usuarioModel.save(addedUser);
        System.out.println("Datos añadidos-------->");
        usuarioModel.get();
        //Se almacena documento "usuario" (recien agregado) para obtener sus propiedades
        //Se obtiene solo ID
        ObjectId idUser=addedUser.getObjectId("_id");
        System.out.println("Dato buscado por ID "+ idUser);
        Optional<Document> selectedUser= usuarioModel.getById(addedUser);

        selectedUser.ifPresent(currentUser->{
            Document document=new Document("nombre","Marcus Finix").append("edad",36);
            Document updateUser= new Document("$set",document);
            usuarioModel.update(currentUser,updateUser);
        });

        System.out.println("Datos actualizados------->");
        usuarioModel.get();
        Document eliminar=new  Document("_id", idUser);

        usuarioModel.delete(eliminar);
    }

    public static void PhoneMethods(MongoDatabase database){
        TelefonoModel telefonoModel=new TelefonoModel(database);
        System.out.println("------- TELEFONOS -------");
        System.out.println("Datos iniciales---------->");
        telefonoModel.get();
        Document addedPhone=new Document("idUsuario","69664cfb73379901e2cdb304").append("numero","+52 5645-56-56");
        telefonoModel.save(addedPhone);
        System.out.println("Datos añadidos-------->");
        telefonoModel.get();
        //Se almacena documento "telefono" (recien agregado) para obtener sus propiedades
        //Se obtiene solo ID
        ObjectId idPhone=addedPhone.getObjectId("_id");
        System.out.println("Dato buscado por ID "+ idPhone);
        Optional<Document> selectedUser= telefonoModel.getById(addedPhone);

        selectedUser.ifPresent(currentUser->{
            Document document=new Document("idUsuario","69664cfb73379901e2cdb304").append("numero","+52 5645-56-56").append("tipo","móvil");
            Document updateUser= new Document("$set",document);
            telefonoModel.update(currentUser,updateUser);
        });

        System.out.println("Datos actualizados------->");
        telefonoModel.get();
        Document eliminar=new  Document("_id", idPhone);

        telefonoModel.delete(eliminar);
    }

    public static void AddressMethods(MongoDatabase database){
        DireccionModel direccionModel=new DireccionModel(database);
        System.out.println("------- DIRECCIONES -------");
        System.out.println("Datos iniciales---------->");
        direccionModel.get();
        Document addedAddress=new Document("idUsuario","69664cfb73379901e2cdb304")
                .append("calle","Ponciano Diaz")
                .append("numero",500)
                .append("estado","Tamaulipas");
        direccionModel.save(addedAddress);
        System.out.println("Datos añadidos-------->");
        direccionModel.get();
        //Se almacena documento "direccion" (recien agregado) para obtener sus propiedades
        //Se obtiene solo ID
        ObjectId idAddress=addedAddress.getObjectId("_id");
        System.out.println("Dato buscado por ID "+ idAddress);
        Optional<Document> selectedUser= direccionModel.getById(addedAddress);

        selectedUser.ifPresent(currentUser->{
            Document document=new Document("idUsuario","69664cfb73379901e2cdb304").append("numero",505).append("estado","LOCUS");
            Document updateUser= new Document("$set",document);
            direccionModel.update(currentUser,updateUser);
        });

        System.out.println("Datos actualizados------->");
        direccionModel.get();
        Document eliminar=new  Document("_id", idAddress);

        direccionModel.delete(eliminar);
    }
}
