/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.repository.impl;

/**
 *
 * @author Korisnik
 */

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import njt.seminarski.entity.impl.Pacijent;
import njt.seminarski.repository.MyAppRepository;
import org.springframework.stereotype.Repository;

@Repository
public class PacijentRepository implements MyAppRepository<Pacijent, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Pacijent> findAll() {
        return entityManager.createQuery("SELECT p FROM Pacijent p", Pacijent.class).getResultList();
    }

    @Override
    public Pacijent findById(Long id) throws Exception {
        Pacijent pacijent = entityManager.find(Pacijent.class, id);
        if (pacijent == null) {
            throw new Exception("Pacijent nije pronađen!");
        }
        return pacijent;
    }

    @Override
    @Transactional
    public void save(Pacijent entity) {
        if (entity.getPacijentID() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Pacijent pacijent = entityManager.find(Pacijent.class, id);
        if (pacijent != null) {
            entityManager.remove(pacijent);
        }
    }
    
    public List<Pacijent> searchByName(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }

        String[] parts = keyword.trim().split("\\s+");
        String jpql;

        if (parts.length == 1) {
            jpql = "SELECT p FROM Pacijent p WHERE LOWER(p.ime) LIKE LOWER(:param) OR LOWER(p.prezime) LIKE LOWER(:param)";
            return entityManager.createQuery(jpql, Pacijent.class)
                    .setParameter("param", "%" + parts[0] + "%")
                    .getResultList();
        } else {
            jpql = "SELECT p FROM Pacijent p WHERE LOWER(p.ime) LIKE LOWER(:ime) AND LOWER(p.prezime) LIKE LOWER(:prezime)";
            return entityManager.createQuery(jpql, Pacijent.class)
                    .setParameter("ime", "%" + parts[0] + "%")
                    .setParameter("prezime", "%" + parts[1] + "%")
                    .getResultList();
        }
    }

    public boolean existsByEmail(String email) {
        Long count = entityManager.createQuery(
            "SELECT COUNT(p) FROM Pacijent p WHERE LOWER(p.email) = LOWER(:email)",
            Long.class
        )
        .setParameter("email", email)
        .getSingleResult();

        return count > 0;
    }

}

