/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package njt.seminarski.repository.impl;

/**
 *
 * @author Korisnik
 */

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;
import njt.seminarski.entity.impl.Mesto;
import org.springframework.stereotype.Repository;

@Repository
public class MestoRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public List<Mesto> findAll() {
        return entityManager.createQuery("SELECT m FROM Mesto m", Mesto.class).getResultList();
    }

     public Mesto findById(Long id) {
        Mesto m = entityManager.find(Mesto.class, id);
        return m;
    }
}
