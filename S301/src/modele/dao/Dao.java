package modele.dao;

import java.util.List;

public interface Dao<T> {

    /**
     * Recherche un objet par son/ses identifiant(s).
     * @param id les identifiants sous forme de chaîne de caractères.
     * @return l'objet trouvé ou null s'il n'existe pas.
     */
    T findById(String... id);

    /**
     * Récupère tous les objets.
     * @return une liste contenant tous les objets.
     */
    List<T> findAll();

    /**
     * Sauvegarde un nouvel objet.
     * @param obj l'objet à sauvegarder.
     */
    void create(T obj);

    /**
     * Met à jour un objet existant.
     * @param obj l'objet à mettre à jour.
     */
    void update(T obj);

    /**
     * Supprime un objet par son/ses identifiant(s).
     * @param id les identifiants de l'objet à supprimer.
     */
    void delete(T obj);
}