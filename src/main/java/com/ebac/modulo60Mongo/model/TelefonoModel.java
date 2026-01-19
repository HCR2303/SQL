package com.ebac.modulo60Mongo.model;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.Objects;
import java.util.Optional;

public class TelefonoModel {
    private MongoCollection<Document> collection;
    public TelefonoModel(MongoDatabase database){
        collection= database.getCollection("telefonos");
    }
    public void save (Document document){
        collection.insertOne(document);
    }
    public void get(){
        FindIterable<Document> telefonos=collection.find();
        for (Document telefono:telefonos){
            ObjectId id= telefono.getObjectId("_id");
            String idUsuario=telefono.getString("idUsuario");
            String numero=telefono.getString("numero");
            String tipo=telefono.getString("tipo");
            System.out.println("Telefono{ id: "+ id +
                    ", idUsuario: "+ idUsuario +
                    ", número: "+ numero +
                    ", tipo: "+tipo+"}");
        }
    }

    public Optional<Document> getById (Document document){
        Document telefono=collection.find(document).first();
        if (!Objects.isNull(telefono)){
            ObjectId id= telefono.getObjectId("_id");
            String idUsuario=telefono.getString("idUsuario");
            String numero=telefono.getString("numero");
            String tipo=telefono.getString("tipo");
            System.out.println("Telefono{ id: "+ id +
                    ", idUsuario: "+ idUsuario +
                    ", número: "+ numero +
                    ", tipo: "+tipo+"}");

            return Optional.of(telefono);
        }

        return Optional.empty();
    }

    public void update(Document actual, Document nuevo){
        UpdateResult updateResult=collection.updateOne(actual, nuevo);

        if (updateResult.getModifiedCount()>0){
            System.out.println("Actualización exitosa");
        }else {
            System.out.println("No fue fue encontrado el objeto a actualizar");
        }
    }

    public void delete(Document elemento){
        DeleteResult deleteResult=collection.deleteOne(elemento);
        if (deleteResult.getDeletedCount()>0){
            System.out.println("Eliminación exitosa");
        }else {
            System.out.println("No fue fue encontrado el objeto a eliminar");
        }
    }


}
