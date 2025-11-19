/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.mappper.impl;

/**
 *
 * @author Korisnik
 */
import njt.seminarski.dto.impl.UslugaDto;
import njt.seminarski.entity.impl.Usluga;
import njt.seminarski.mappper.DtoEntityMapper;
import org.springframework.stereotype.Component;

@Component
public class UslugaMapper implements DtoEntityMapper<UslugaDto, Usluga> {

    @Override
    public UslugaDto toDto(Usluga entity) {
        if (entity == null) return null;

        UslugaDto dto = new UslugaDto();
        dto.setUslugaID(entity.getUslugaID());
        dto.setNaziv(entity.getNaziv());
        dto.setOpis(entity.getOpis());
        dto.setCena(entity.getCena());
        
        return dto;
    }

    @Override
    public Usluga toEntity(UslugaDto dto) {
        if (dto == null) return null;

        Usluga entity = new Usluga();
        entity.setUslugaID(dto.getUslugaID());
        entity.setNaziv(dto.getNaziv());
        entity.setOpis(dto.getOpis());
        entity.setCena(dto.getCena());
        
        return entity;
    }
}
