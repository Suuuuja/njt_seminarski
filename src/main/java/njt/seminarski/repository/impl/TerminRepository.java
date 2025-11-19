/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import njt.seminarski.dto.impl.StavkaDto;
import njt.seminarski.entity.impl.Pacijent;
import njt.seminarski.entity.impl.StavkaTermina;
import njt.seminarski.entity.impl.Stomatolog;
import njt.seminarski.entity.impl.Termin;
import njt.seminarski.entity.impl.Usluga;
import njt.seminarski.repository.MyAppRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 *
 * @author Korisnik
 */
@Repository
public class TerminRepository implements MyAppRepository<Termin, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Termin> findAll() {
        return entityManager.createQuery("SELECT t FROM Termin t", Termin.class)
                .getResultList();
    }
    public List<Termin> findByStomatologId(Long stomatologId) {
    return entityManager.createQuery(
            "SELECT t FROM Termin t WHERE t.stomatolog.stomatologID = :id",
            Termin.class)
        .setParameter("id", stomatologId)
        .getResultList();
    }

    @Override
    public Termin findById(Long id) throws Exception {
        Termin termin = entityManager.find(Termin.class, id);
        if (termin == null) {
            throw new Exception("Termin nije pronađen!");
        }
        return termin;
    }

    @Override
    @Transactional
    public void save(Termin entity) {
        if (entity.getTerminID() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Termin termin = entityManager.find(Termin.class, id);
        if (termin != null) {
            entityManager.remove(termin);
        }
    }
    
    public boolean existsByUslugaId(Long uslugaId) {
        Long count = entityManager.createQuery(
                "SELECT COUNT(s) FROM StavkaTermina s WHERE s.usluga.uslugaID = :uslugaId",
                Long.class)
            .setParameter("uslugaId", uslugaId)
            .getSingleResult();
        return count > 0;
    }



}
