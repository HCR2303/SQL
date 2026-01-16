package com.ebac.modulo59.model;

import com.ebac.modulo59.dto.Direccion;
import com.ebac.modulo59.dto.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class DireccionModel {
    private final EntityManager entityManager;

    public DireccionModel(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Direccion direccion){
        EntityTransaction transaction= entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.persist(direccion);//persist es un comando para modificar datos
            System.out.println("Dirección añadida con éxito");
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }
    }

    public void update(Direccion direccion){
        EntityTransaction transaction= entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.merge(direccion);//merge es un comando que compara y actualiza
            System.out.println("Dirección actualizada con éxito");
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }
    }

    public Direccion getById(int id){
        return entityManager.find(Direccion.class,id);
    }

    public void delete(Direccion direccion){
        EntityTransaction transaction= entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.remove(direccion);//remove es un comando que borra un elemento
            System.out.println("Dirección eliminada con éxito");
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }
    }
}
