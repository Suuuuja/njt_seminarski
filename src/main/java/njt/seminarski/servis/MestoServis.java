/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.servis;

import java.util.List;
import java.util.stream.Collectors;
import njt.seminarski.dto.impl.MestoDto;
import njt.seminarski.mappper.impl.MestoMapper;
import njt.seminarski.repository.impl.MestoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Korisnik
 */


@Service
public class MestoServis {

    private final MestoRepository mestoRepository;
    private final MestoMapper mestoMapper;

    @Autowired
    public MestoServis(MestoRepository mestoRepository, MestoMapper mestoMapper) {
        this.mestoRepository = mestoRepository;
        this.mestoMapper = mestoMapper;
    }

    public List<MestoDto> findAll() {
        return mestoRepository.findAll()
                .stream()
                .map(mestoMapper::toDto)
                .collect(Collectors.toList());
    }
}
