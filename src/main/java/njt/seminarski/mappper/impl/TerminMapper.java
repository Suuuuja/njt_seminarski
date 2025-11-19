/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.mappper.impl;

/**
 *
 * @author Korisnik
 */
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;
import njt.seminarski.dto.impl.StavkaDto;
import njt.seminarski.dto.impl.TerminDto;
import njt.seminarski.entity.impl.Pacijent;
import njt.seminarski.entity.impl.StavkaTermina;
import njt.seminarski.entity.impl.Stomatolog;
import njt.seminarski.entity.impl.Termin;
import njt.seminarski.mappper.DtoEntityMapper;

@Component
public class TerminMapper implements DtoEntityMapper<TerminDto, Termin> {

    @Autowired
    private StavkaMapper stavkaMapper;

    @Override
    public TerminDto toDto(Termin entity) {
        if (entity == null) return null;

        TerminDto dto = new TerminDto();
        dto.setTerminID(entity.getTerminID());
        dto.setDatumVreme(entity.getDatumVreme());
        dto.setOpis(entity.getOpis());
        dto.setUkupnaVrednost(entity.getUkupnaVrednost());

        // 🔹 Pacijent podaci
        Pacijent p = entity.getPacijent();
        if (p != null) {
            dto.setPacijentId(p.getPacijentID());
            dto.setPacijentIme(p.getIme());
            dto.setPacijentPrezime(p.getPrezime());
        }

        // 🔹 Stomatolog podaci
        Stomatolog s = entity.getStomatolog();
        if (s != null) {
            dto.setStomatologId(s.getStomatologID());
        }

        // 🔹 Stavke
        List<StavkaDto> stavkeDto = entity.getStavke().stream()
                .map(stavkaMapper::toDto)
                .collect(Collectors.toList());
        dto.setStavke(stavkeDto);

        return dto;
    }

    @Override
    public Termin toEntity(TerminDto dto) {
        if (dto == null) return null;

        Termin entity = new Termin();
        entity.setTerminID(dto.getTerminID());
        entity.setDatumVreme(dto.getDatumVreme());
        entity.setOpis(dto.getOpis());
        entity.setUkupnaVrednost(dto.getUkupnaVrednost());

        // 🔹 Stavke
        if (dto.getStavke() != null) {
            List<StavkaTermina> stavke = dto.getStavke().stream()
                    .map(stavkaMapper::toEntity)
                    .collect(Collectors.toList());

            for (StavkaTermina s : stavke) {
                s.setTermin(entity);
            }

            entity.setStavke(stavke);
        }

        return entity;
    }
}
