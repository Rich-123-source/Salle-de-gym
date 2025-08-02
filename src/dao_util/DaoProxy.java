package dao_util;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.util.function.Consumer;
import java.util.function.Function;

public class DaoProxy {
    private EntityManager em;

    public DaoProxy(EntityManager em) {
        this.em = em;
    }

    public void executeConsumer(Consumer<EntityManager> action){
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        action.accept(em);
        transaction.commit();
    }

    public <R> R executerFunction(Function<EntityManager, R> function){
        EntityTransaction transaction = em.getTransaction();
        transaction.begin();
        R result = function.apply(em);
        transaction.commit();
        return result;
    }
}
