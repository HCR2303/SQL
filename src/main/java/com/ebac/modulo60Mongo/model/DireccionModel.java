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

public class DireccionModel {
    private MongoCollection<Document> collection;
    public DireccionModel(MongoDatabase database){
        collection= database.getCollection("direcciones");
    }

    public void save(Document document){
        collection.insertOne(document);
    }

    public void get(){
        FindIterable<Document> direcciones=collection.find();
        for (Document direccion:direcciones){
            ObjectId id= direccion.getObjectId("_id");
            String idUsuario=direccion.getString("idUsuario");
            String calle=direccion.getString("calle");
            int numero=direccion.getInteger("numero");
            String estado=direccion.getString("estado");
            System.out.println("Dirección{ id: "+ id +
                    ", idUsuario: "+ idUsuario +
                    ", calle: "+ calle +
                    ", numero: "+ numero +
                    ", estado: "+estado+"}");
        }
    }

    public Optional<Document> getById (Document document){
        Document direccion=collection.find(document).first();
        if (!Objects.isNull(direccion)){
            ObjectId id= direccion.getObjectId("_id");
            String idUsuario=direccion.getString("idUsuario");
            String calle=direccion.getString("calle");
            int numero=direccion.getInteger("numero");
            String estado=direccion.getString("estado");
            System.out.println("Dirección{ id: "+ id +
                    ", idUsuario: "+ idUsuario +
                    ", calle: "+ calle +
                    ", numero: "+ numero +
                    ", estado: "+estado+"}");

            return Optional.of(direccion);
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
