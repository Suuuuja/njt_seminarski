/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.mappper.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import njt.seminarski.dto.impl.PacijentDto;

import njt.seminarski.entity.impl.Mesto;
import njt.seminarski.entity.impl.Pacijent;
import njt.seminarski.mappper.DtoEntityMapper;
import org.springframework.stereotype.Component;



@Component
public class PacijentMapper implements DtoEntityMapper<PacijentDto, Pacijent> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public PacijentDto toDto(Pacijent e) {
        Long mestoId = e.getMesto() != null ? e.getMesto().getMestoID() : null;
        String naziv="-";
        if(mestoId!=null){  naziv=e.getMesto().getNaziv();}
        return new PacijentDto(
                e.getPacijentID(),
                e.getIme(),
                e.getPrezime(),
                e.getTelefon(),
                e.getEmail(),
                mestoId,
                naziv
        );
    }

    @Override
    public Pacijent toEntity(PacijentDto t) {
        Pacijent p = new Pacijent();
        p.setPacijentID(t.getPacijentID());
        p.setIme(t.getIme());
        p.setPrezime(t.getPrezime());
        p.setTelefon(t.getTelefon());
        p.setEmail(t.getEmail());

        // KLJUČ: umesto new Mesto() koristi se managed referenca
        if (t.getMestoId() != null) {
            p.setMesto(entityManager.getReference(Mesto.class, t.getMestoId()));
        } else {
            p.setMesto(null);
        }

        return p;
    }
}


