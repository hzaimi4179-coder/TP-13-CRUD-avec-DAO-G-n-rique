package ma.projet.dao;

import ma.projet.bean.Identifiable;
import java.util.List;

public interface Dao<T extends Identifiable> {
    void create(T obj);          // INSERT
    T update(T obj);             // UPDATE, retourne l’objet modifié
    boolean delete(int id);      // DELETE, true si suppression réussie
    T findById(int id);          // SELECT by ID
    List<T> findAll();           // SELECT all
}
