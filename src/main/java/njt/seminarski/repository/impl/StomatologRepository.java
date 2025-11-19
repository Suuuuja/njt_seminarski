/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import njt.seminarski.entity.impl.Stomatolog;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Korisnik
 */


@Repository
@Transactional
public class StomatologRepository {

    @PersistenceContext
    private EntityManager em;

    public List<Stomatolog> findAll() {
        return em.createQuery("SELECT s FROM Stomatolog s", Stomatolog.class)
                 .getResultList();
    }

    public Stomatolog findByUsername(String username) {
        List<Stomatolog> list = em.createQuery(
                "SELECT s FROM Stomatolog s WHERE s.username = :u", Stomatolog.class)
                .setParameter("u", username)
                .getResultList();

        return list.isEmpty() ? null : list.get(0);
    }
}
