/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.mappper.impl;

import njt.seminarski.dto.impl.StomatologDto;
import njt.seminarski.entity.impl.Stomatolog;
import njt.seminarski.mappper.DtoEntityMapper;
import org.springframework.stereotype.Component;

/**
 *
 * @author Korisnik
 */

@Component
public class StomatologMapper implements DtoEntityMapper<StomatologDto, Stomatolog> {

    @Override
    public StomatologDto toDto(Stomatolog e) {
        if (e == null) return null;

        return new StomatologDto(
            e.getStomatologID(),
            e.getIme(),
            e.getPrezime(),
            e.getUsername(),
            e.getEmail() 
        );
    }

    @Override
    public Stomatolog toEntity(StomatologDto dto) {
        if (dto == null) return null;

        Stomatolog s = new Stomatolog();
        s.setStomatologID(dto.getStomatologID());
        s.setIme(dto.getIme());
        s.setPrezime(dto.getPrezime());
        s.setUsername(dto.getUsername());
        s.setEmail(dto.getEmail());
        
        return s;
    }
}
