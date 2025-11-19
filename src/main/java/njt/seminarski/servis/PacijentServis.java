/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.servis;

import jakarta.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;
import njt.seminarski.dto.impl.PacijentDto;
import njt.seminarski.entity.impl.Mesto;
import njt.seminarski.entity.impl.Pacijent;
import njt.seminarski.mappper.impl.PacijentMapper;
import njt.seminarski.repository.impl.MestoRepository;
import njt.seminarski.repository.impl.PacijentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 *
 * @author Korisnik
 */




@Service
public class PacijentServis {

    private final PacijentMapper pacijentMapper;
    private final PacijentRepository pacijentRepository;
    private final MestoRepository mestoRepository; 

    public PacijentServis(PacijentMapper pacijentMapper, PacijentRepository pacijentRepository, 
        MestoRepository mestoRepository) {
        this.pacijentMapper = pacijentMapper;
        this.pacijentRepository = pacijentRepository;
        this.mestoRepository = mestoRepository;
    }
    
    public List<PacijentDto> findAll() {
        return pacijentRepository.findAll()
                .stream()
                .map(pacijentMapper::toDto)
                .collect(Collectors.toList());
    }
     public void deleteById(Long id) {
        pacijentRepository.deleteById(id);
    }
    public PacijentDto create(PacijentDto pacijentDto) {
       if (pacijentDto.getEmail() != null && pacijentRepository.existsByEmail(pacijentDto.getEmail())) {
        throw new RuntimeException("Pacijent sa tim mejlom već postoji!");
    }
        Pacijent pacijent = pacijentMapper.toEntity(pacijentDto);
        if (pacijentDto.getMestoId() != null) {
                Mesto postojeceMesto = mestoRepository.findById(pacijentDto.getMestoId());
                pacijent.setMesto(postojeceMesto);
            }
        pacijentRepository.save(pacijent);
        return pacijentMapper.toDto(pacijent);
        }

    
 public List<PacijentDto> search(String keyword) {
    return pacijentRepository.searchByName(keyword)
            .stream()
            .map(pacijentMapper::toDto)
            .collect(Collectors.toList());
}
public PacijentDto update(PacijentDto dto) {
    List<Pacijent> svi = pacijentRepository.findAll();

    for (Pacijent p : svi) {
        if (p.getEmail() != null &&
            dto.getEmail() != null &&
            p.getEmail().equalsIgnoreCase(dto.getEmail()) &&
            !p.getPacijentID().equals(dto.getPacijentID())) {
            throw new RuntimeException("Pacijent sa tim emailom već postoji!");
        }
    }

    Pacijent updated = pacijentMapper.toEntity(dto);
    pacijentRepository.save(updated);
    return pacijentMapper.toDto(updated);
}


}

