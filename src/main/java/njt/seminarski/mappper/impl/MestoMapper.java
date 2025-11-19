/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.mappper.impl;

import njt.seminarski.dto.impl.MestoDto;
import njt.seminarski.entity.impl.Mesto;
import njt.seminarski.mappper.DtoEntityMapper;
import org.springframework.stereotype.Component;

/**
 *
 * @author Korisnik
 */


@Component
public class MestoMapper implements DtoEntityMapper<MestoDto, Mesto> {

    @Override
    public MestoDto toDto(Mesto e) {
        return new MestoDto(
                e.getMestoID(),
                e.getNaziv()
        );
    }

    @Override
    public Mesto toEntity(MestoDto t) {
        Mesto m = new Mesto(t.getMestoId());
        m.setMestoID(t.getMestoId());
        m.setNaziv(t.getNaziv());
        return m;
    }
}

