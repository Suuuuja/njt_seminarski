/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.servis;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import njt.seminarski.dto.impl.StavkaDto;
import njt.seminarski.dto.impl.TerminDto;
import njt.seminarski.entity.impl.Pacijent;
import njt.seminarski.entity.impl.StavkaTermina;
import njt.seminarski.entity.impl.Stomatolog;
import njt.seminarski.entity.impl.Termin;
import njt.seminarski.entity.impl.Usluga;
import njt.seminarski.mappper.impl.TerminMapper;
import njt.seminarski.repository.impl.TerminRepository;
import njt.seminarski.repository.impl.UslugaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 *
 * @author Korisnik
 */



@Service
public class TerminServis {

    @Autowired
    private TerminRepository terminRepository;

    @Autowired
    private UslugaRepository uslugaRepository;

    @Autowired
    private TerminMapper terminMapper;

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public TerminDto create(TerminDto dto) throws Exception {
       
        Termin termin = new Termin();
        termin.setDatumVreme(dto.getDatumVreme());
        termin.setOpis(dto.getOpis());

        if (dto.getPacijentId() == null) {
            throw new Exception("Pacijent ID je obavezan!");
        }
        Pacijent pacijent = em.getReference(Pacijent.class, dto.getPacijentId());
        termin.setPacijent(pacijent);

        if (dto.getStomatologId() == null) {
            throw new Exception("Stomatolog ID je obavezan!");
        }
        Stomatolog stomatolog = em.getReference(Stomatolog.class, dto.getStomatologId());
        termin.setStomatolog(stomatolog);

        
        if (dto.getStavke() == null || dto.getStavke().isEmpty()) {
            throw new Exception("Termin mora sadržati barem jednu stavku!");
        }

        double ukupno = 0.0;
        int rb = 1;

        for (StavkaDto sDto : dto.getStavke()) {
            StavkaTermina stavka = new StavkaTermina();

            StavkaTermina.StavkaKey key = new StavkaTermina.StavkaKey(rb, null);
            stavka.setId(key);

            
            if (sDto.getUsluga() == null || sDto.getUsluga().getUslugaID() == null) {
                throw new Exception("Usluga mora biti izabrana!");
            }
            Usluga usluga = em.getReference(Usluga.class, sDto.getUsluga().getUslugaID());
            stavka.setUsluga(usluga);

            
            int kolicina = sDto.getKolicina() != null ? sDto.getKolicina() : 1;
            stavka.setKolicina(kolicina);
            double iznos = usluga.getCena() * kolicina;
            stavka.setIznos(iznos);

            
            stavka.setTermin(termin);

            termin.getStavke().add(stavka);

            ukupno += iznos;
            rb++;
        }

       
        termin.setUkupnaVrednost(ukupno);

        terminRepository.save(termin);

        return terminMapper.toDto(termin);
    }

   
    public List<TerminDto> findAll() {
        return terminRepository.findAll()
                .stream()
                .map(terminMapper::toDto)
                .toList();
    }
    public List<TerminDto> findByStomatologId(Long stomatologId) {
    return terminRepository.findByStomatologId(stomatologId)
            .stream()
            .map(terminMapper::toDto)
            .toList();
    }

    public TerminDto findById(Long id) throws Exception {
        Termin termin = terminRepository.findById(id);
        return terminMapper.toDto(termin);
    }

    @Transactional
    public void deleteById(Long id) {
        terminRepository.deleteById(id);
    }
  @Transactional
public TerminDto update(Long id, TerminDto dto) throws Exception {
    
    Termin termin = terminRepository.findById(id);

    if (termin == null) {
        throw new Exception("Termin nije pronađen!");
    }

    termin.setDatumVreme(dto.getDatumVreme());
    termin.setOpis(dto.getOpis());

    if (dto.getPacijentId() != null) {
        Pacijent pacijent = em.getReference(Pacijent.class, dto.getPacijentId());
        termin.setPacijent(pacijent);
    }

    if (dto.getStomatologId() != null) {
        Stomatolog stomatolog = em.getReference(Stomatolog.class, dto.getStomatologId());
        termin.setStomatolog(stomatolog);
    }

    termin.getStavke().clear();
    em.flush();

    double ukupno = 0.0;
    int rb = 1;

    for (StavkaDto sDto : dto.getStavke()) {
        StavkaTermina stavka = new StavkaTermina();
        StavkaTermina.StavkaKey key = new StavkaTermina.StavkaKey(rb, termin.getTerminID());
        stavka.setId(key);

        if (sDto.getUsluga() == null || sDto.getUsluga().getUslugaID() == null) {
            throw new Exception("Usluga mora biti izabrana!");
        }

        Usluga usluga = em.getReference(Usluga.class, sDto.getUsluga().getUslugaID());
        stavka.setUsluga(usluga);

        int kolicina = (sDto.getKolicina() != null) ? sDto.getKolicina() : 1;
        stavka.setKolicina(kolicina);
        double iznos = usluga.getCena() * kolicina;
        stavka.setIznos(iznos);
        stavka.setTermin(termin);

        termin.getStavke().add(stavka);
        ukupno += iznos;
        rb++;
    }

    termin.setUkupnaVrednost(ukupno);
    terminRepository.save(termin);

    return terminMapper.toDto(termin);
}

}
