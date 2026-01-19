package com.ebac.modulo60MySQL.model;

import com.ebac.modulo60MySQL.dto.Telefono;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class TelefonoModel {
    private final EntityManager entityManager;

    public TelefonoModel(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Telefono telefono){
        EntityTransaction transaction= entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.persist(telefono);//persist es un comando para modificar datos
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }
    }

    public void update(Telefono telefono){
        EntityTransaction transaction= entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.merge(telefono);//merge es un comando que compara y actualiza
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }
    }

    public Telefono getById(int id){
        return entityManager.find(Telefono.class,id);
    }

    public void delete(Telefono telefono){
        EntityTransaction transaction= entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.remove(telefono);//remove es un comando que borra un elemento
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }
    }

}
