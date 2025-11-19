/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.controller;

/**
 *
 * @author Korisnik
 */


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.web.bind.annotation.RequestBody;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import njt.seminarski.dto.impl.PacijentDto;
import njt.seminarski.servis.PacijentServis;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;


@RestController
@RequestMapping("/api/pacijenti")
@CrossOrigin(origins = "*")
public class PacijentController {

    private final PacijentServis pacijentServis;

    public PacijentController(PacijentServis pacijentServis) {
        this.pacijentServis = pacijentServis;
    }

    @GetMapping
    public ResponseEntity<List<PacijentDto>> getAll() {
        return new ResponseEntity<>(pacijentServis.findAll(), HttpStatus.OK);
    }
   @GetMapping("/search")
public ResponseEntity<List<PacijentDto>> searchPacijenti(@RequestParam String keyword) {
    return new ResponseEntity<>(pacijentServis.search(keyword), HttpStatus.OK);
}


    @PostMapping
public ResponseEntity<?> addPacijent(@Valid @RequestBody PacijentDto dto) {
    try {
        PacijentDto saved = pacijentServis.create(dto);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    } catch (RuntimeException e) {
        return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    } catch (Exception e) {
        return new ResponseEntity<>("Greška pri dodavanju pacijenta.", HttpStatus.BAD_REQUEST);
    }
}


@PutMapping("/{id}")
public ResponseEntity<?> updatePacijent(@PathVariable Long id,
                                        @Valid @RequestBody PacijentDto dto) {
    dto.setPacijentID(id);
    try {
        PacijentDto updated = pacijentServis.update(dto);
        return ResponseEntity.ok(updated);

    } catch (RuntimeException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(e.getMessage());

    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Neočekivana greška na serveru!");
    }
}
   @DeleteMapping("/{id}")
public ResponseEntity<String> delete(@PathVariable Long id) {
    try {
        pacijentServis.deleteById(id);
        return new ResponseEntity<>("Pacijent uspešno obrisan.", HttpStatus.OK);
    } catch (org.springframework.dao.DataIntegrityViolationException ex) {
        return new ResponseEntity<>(
            "Ne možete obrisati pacijenta koji ima zakazane termine!",
            HttpStatus.BAD_REQUEST
        );
    } catch (Exception ex) {
        return new ResponseEntity<>("Pacijent ne postoji: " + id, HttpStatus.NOT_FOUND);
    }
}

}

