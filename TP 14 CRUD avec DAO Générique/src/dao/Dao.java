/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;
import bean.Identifiable;
import java.util.List;
/**
 *
 * @author pc
 */
/**
 * Interface CRUD générique sur T, qui doit exposer getId().
 */
public interface Dao<T extends Identifiable> {
    void create(T obj);            // INSERT
    T update(T obj);               // UPDATE, retourne l’objet modifié (ou null si non trouvé)
    boolean delete(int id);        // DELETE, true si un enregistrement a été supprimé
    T findById(int id);            // SELECT by PK
    List<T> findAll();             // SELECT all
}