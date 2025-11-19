/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.mappper.impl;

/**
 *
 * @author Korisnik
 */
import njt.seminarski.dto.impl.StavkaDto;
import njt.seminarski.entity.impl.StavkaTermina;
import njt.seminarski.mappper.DtoEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StavkaMapper implements DtoEntityMapper<StavkaDto, StavkaTermina> {

    @Autowired
    private UslugaMapper uslugaMapper;

    @Override
    public StavkaDto toDto(StavkaTermina entity) {
        if (entity == null) return null;

        StavkaDto dto = new StavkaDto();
        dto.setRb(entity.getId().getRb());
        dto.setKolicina(entity.getKolicina());
        dto.setIznos(entity.getIznos());
        dto.setUsluga(uslugaMapper.toDto(entity.getUsluga()));
        return dto;
    }

    @Override
    public StavkaTermina toEntity(StavkaDto dto) {
        if (dto == null) return null;

        StavkaTermina entity = new StavkaTermina();
        StavkaTermina.StavkaKey key = new StavkaTermina.StavkaKey();
        key.setRb(dto.getRb());
        // terminId se kasnije popunjava kroz Termin (Hibernate to radi preko @MapsId)
        entity.setId(key);

        entity.setKolicina(dto.getKolicina());
        entity.setIznos(dto.getIznos());
        entity.setUsluga(uslugaMapper.toEntity(dto.getUsluga()));

        return entity;
    }
}
