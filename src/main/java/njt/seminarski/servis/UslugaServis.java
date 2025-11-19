/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.servis;

/**
 *
 * @author Korisnik
 */
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import njt.seminarski.dto.impl.PacijentDto;
import njt.seminarski.dto.impl.UslugaDto;
import njt.seminarski.entity.impl.Usluga;
import njt.seminarski.mappper.impl.UslugaMapper;
import njt.seminarski.repository.impl.TerminRepository;
import njt.seminarski.repository.impl.UslugaRepository;

@Service
public class UslugaServis {

    @Autowired
    private final UslugaRepository uslugaRepository;
    private final UslugaMapper uslugaMapper;
    private final TerminRepository terminRepository;


    public UslugaServis(UslugaRepository uslugaRepository, UslugaMapper uslugaMapper, TerminRepository terminRepository) {
        this.uslugaRepository = uslugaRepository;
        this.uslugaMapper = uslugaMapper;
        this.terminRepository = terminRepository;
    }
    
    
    public List<Usluga> findAll() {
        return uslugaRepository.findAll();
    }
    public List<UslugaDto> search(String keyword) {
    return uslugaRepository.searchByName(keyword)
            .stream()
            .map(uslugaMapper::toDto)
            .collect(Collectors.toList());
    }
    public Usluga findById(Long id) throws Exception {
        return uslugaRepository.findById(id);
    }

    @Transactional
    public void save(Usluga usluga) {
        uslugaRepository.save(usluga);
    }

    @Transactional
    public void deleteById(Long id) {
        boolean koristiSe = terminRepository.existsByUslugaId(id);
    if (koristiSe) {
        throw new RuntimeException("Usluga se koristi u terminima i ne može se obrisati!");
    }
        uslugaRepository.deleteById(id);
    }
}
