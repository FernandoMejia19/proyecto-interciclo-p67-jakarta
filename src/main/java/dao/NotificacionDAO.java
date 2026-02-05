package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import model.Notificacion;

public class NotificacionDAO {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("SimplePU");

    public void guardar(Notificacion n) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(n);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
