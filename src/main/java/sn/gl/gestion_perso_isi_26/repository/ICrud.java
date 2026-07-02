
package sn.gl.gestion_perso_isi_26.repository;

import java.util.List;
import java.util.Optional;

public interface ICrud<T> {

    // Créer
    void insert(T entity);

    // Lire (Find by ID)
    T findById(int id);
    // Ou avec Optional (recommandé)
    // Optional<T> findById(int id);

    // Lire (Tous)
    List<T> findAll();

    // Mettre à jour
    void update(T entity);

    // Supprimer
    void delete(int id);

    // Vérifier l'existence
    boolean existsById(int id);
}