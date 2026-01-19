package com.ebac.modulo60MySQL.model;

import com.ebac.modulo60MySQL.dto.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class UsuarioModel {
    private final EntityManager entityManager;

    public UsuarioModel(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public void save(Usuario usuario){
        EntityTransaction transaction= entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.persist(usuario);//persist es un comando para modificar datos
            System.out.println("Usuario añadido con éxito");
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }
    }

    public void update(Usuario usuario){
        EntityTransaction transaction= entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.merge(usuario);//merge es un comando que compara y actualiza
            System.out.println("Usuario actualizado con éxito");
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }
    }

    public Usuario getById(int id){
        return entityManager.find(Usuario.class,id);
    }

    public void delete(Usuario usuario){
        EntityTransaction transaction= entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.remove(usuario);//remove es un comando que borra un elemento
            System.out.println("Usuario eliminado con éxito");
            transaction.commit();
        }catch (Exception e){
            transaction.rollback();
        }
    }
}
