/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.controller;

import java.util.List;
import java.util.stream.Collectors;
import njt.seminarski.dto.impl.UslugaDto;
import njt.seminarski.mappper.impl.UslugaMapper;
import njt.seminarski.repository.impl.UslugaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Korisnik
 */
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;
import njt.seminarski.entity.impl.Usluga;
import njt.seminarski.servis.UslugaServis;

@RestController
@RequestMapping("/api/usluge")
@CrossOrigin(origins = "*")
public class UslugaController {

    @Autowired
    private UslugaServis uslugaServis;

    @Autowired
    private UslugaMapper uslugaMapper;

   
    @GetMapping
    public ResponseEntity<List<UslugaDto>> findAll() {
        List<UslugaDto> usluge = uslugaServis.findAll()
                .stream()
                .map(uslugaMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(usluge);
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<UslugaDto> findById(@PathVariable Long id) {
        try {
            Usluga usluga = uslugaServis.findById(id);
            return ResponseEntity.ok(uslugaMapper.toDto(usluga));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
    }
     @GetMapping("/search")
    public ResponseEntity<List<UslugaDto>> searchUsluge(@RequestParam String keyword) {
        return new ResponseEntity<>(uslugaServis.search(keyword), HttpStatus.OK);
    }
    
    @PostMapping
public ResponseEntity<String> create(@RequestBody UslugaDto dto) {
    try {
        Usluga usluga = uslugaMapper.toEntity(dto);
        uslugaServis.save(usluga);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("✅ Usluga uspešno dodata!");
    } catch (org.springframework.dao.DataIntegrityViolationException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("⚠️ Usluga sa ovim nazivom već postoji!");
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("❌ Greška pri dodavanju usluge.");
    }
}

 
   @PutMapping("/{id}")
public ResponseEntity<String> update(@PathVariable Long id, @RequestBody UslugaDto dto) {
    try {
        Usluga postojeća = uslugaServis.findById(id);
        if (postojeća == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("❌ Usluga nije pronađena!");
        }

        postojeća.setNaziv(dto.getNaziv());
        postojeća.setOpis(dto.getOpis());
        postojeća.setCena(dto.getCena());

        try {
            uslugaServis.save(postojeća);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            // Baza javlja da već postoji naziv (unique constraint violation)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("⚠️ Usluga sa tim nazivom već postoji!");
        }

        return ResponseEntity.ok("✏️ Usluga uspešno izmenjena!");

    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("❌ Došlo je do greške prilikom izmene usluge!");
    }
}


   
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        try {
            uslugaServis.deleteById(id);
            return ResponseEntity.ok("🗑️ Usluga uspešno obrisana!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("❌ Ne možete obrisati uslugu koja je već korišćena u terminu!");
        }
    }
}
