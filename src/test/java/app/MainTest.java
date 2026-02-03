package app;

import app.config.HibernateTestConfig;
import app.entities.Point;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class MainTest {

    private final EntityManagerFactory emf =
            HibernateTestConfig.getEntityManagerFactory();

    @AfterAll
    void shutdown() {
        emf.close();
    }

    @Test
    void persistsPoints() {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            for (int i = 0; i < 1000; i++) {
                em.persist(new Point(i, i));
            }

            em.getTransaction().commit();

            Long count = em.createQuery(
                            "SELECT COUNT(p) FROM Point p", Long.class)
                    .getSingleResult();

            assertEquals(1000L, count);

        } finally {
            em.close();
        }
    }
}
