package com.ebac.modulo60Mongo.model;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.types.ObjectId;
import org.bson.Document;

import java.util.Objects;
import java.util.Optional;


public class UsuarioModel {
    private MongoCollection<Document> collection;

    public UsuarioModel(MongoDatabase database) {
        collection= database.getCollection("usuarios");
    }

    public void save(Document document){
        collection.insertOne(document);
    }

    public void get(){
        FindIterable<Document> usuarios=collection.find();
        for (Document usuario:usuarios){
            ObjectId id= usuario.getObjectId("_id");
            String nombre= usuario.getString("nombre");
            int edad=usuario.getInteger("edad");
            System.out.println("Usuario{ id: "+id+", nombre: "+nombre +", edad: "+edad);
        }
    }

    public Optional<Document> getById(Document document){
        Document usuario=collection.find(document).first();
        if (!Objects.isNull(usuario)){
            ObjectId id= usuario.getObjectId("_id");
            String nombre= usuario.getString("nombre");
            int edad=usuario.getInteger("edad");
            System.out.println("Usuario{ id: "+id+", nombre: "+nombre +", edad: "+edad);

            return Optional.of(usuario);
        }
        return Optional.empty();
    }

    public void update(Document actual,Document nuevo){
        UpdateResult updateResult=collection.updateOne(actual,nuevo);

        if (updateResult.getModifiedCount()>0){
            System.out.println("Actualización exitosa");
        }else {
            System.out.println("No fue encontrado el objeto a actualizar");
        }
    }

    public void delete(Document elemento){
        DeleteResult deleteResult=collection.deleteOne(elemento);

        if (deleteResult.getDeletedCount()>0){
            System.out.println("Eliminación exitosa");
        }else {
            System.out.println("No fue encontrado el objeto a eliminar");
        }
    }


}
