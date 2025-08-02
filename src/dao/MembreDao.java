package dao;

import entite.Membre;

public class MembreDao extends GenericDao<Membre, Integer> {

    public MembreDao() {
        super();
        classEntity = Membre.class;
        primaryKeyName = "id";
    }

    public Membre findByClient(entite.Client client) {
        try {
            em.clear(); // Détacher tous les objets de la session pour éviter les conflits
            return (Membre) em.createQuery("SELECT m FROM Membre m WHERE m.client = :client")
                    .setParameter("client", client)
                    .getSingleResult();
        } catch (javax.persistence.NoResultException e) {
            return null;
        }
    }
}
