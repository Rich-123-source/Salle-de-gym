package dao;


import dao_util.DaoProxy;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import java.util.List;

public class GenericDao <Entity, Key> {
    protected static EntityManager em ;
    protected DaoProxy dao;
    protected Class<Entity> classEntity;
    protected String primaryKeyName;


    static {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpaPU");
        em = emf.createEntityManager();
    }

    public GenericDao() {
        dao = new DaoProxy(em);
    }

    public GenericDao(Class<Entity> clazz, String pkName) {
            classEntity = clazz;
            primaryKeyName = pkName;
            dao = new DaoProxy(em);
    }


    public void ajouter(Entity entite){
        dao.executeConsumer(entityManager -> {
            em.persist(entite);
        });
    }
    public void modifier(Entity entite){
        dao.executeConsumer(entityManager -> {
            em.merge(entite);
        });

    }
    public void supprimer(Entity entite){
        dao.executeConsumer(entityManager -> {
            Entity attached = entityManager.contains(entite)
                    ? entite
                    : entityManager.merge(entite);
            entityManager.remove(attached);
        });
    }


    public Entity trouver (Key id){
        String className = classEntity.getSimpleName();
        String jpql = "SELECT e FROM " + className +
                " e WHERE " + primaryKeyName + " = :key";
        Query query = em.createQuery(jpql, classEntity);
        query.setParameter("key", id);
        List<Entity> list = query.getResultList();
        if(list.isEmpty()){
            //lever une exception
        }
        return (Entity) query.getResultList().getFirst();
    }

    public List<Entity> listerTous() {
        String className = classEntity.getSimpleName();
        String jpql = "SELECT e FROM " + className + " e";
        Query query = em.createQuery(jpql, classEntity);
        return query.getResultList();
    }
}
