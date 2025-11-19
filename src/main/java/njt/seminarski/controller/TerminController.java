/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.controller;

import java.util.List;
import njt.seminarski.dto.impl.TerminDto;
import njt.seminarski.servis.TerminServis;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Korisnik
 */

@RestController
@RequestMapping("/api/termini")
@CrossOrigin(origins = "*") 
public class TerminController {

    @Autowired
    private TerminServis terminServis;

    @PostMapping
    public ResponseEntity<TerminDto> create(@RequestBody TerminDto dto) {
        try {
            TerminDto saved = terminServis.create(dto);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(null);
        }
    }

    
    
    @GetMapping
    public ResponseEntity<List<TerminDto>> getAll() {
        try {
            List<TerminDto> termini = terminServis.findAll();
            return ResponseEntity.ok(termini);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    @GetMapping("/stomatolog/{id}")
    public ResponseEntity<List<TerminDto>> getByStomatolog(@PathVariable Long id) {
        try {
            List<TerminDto> termini = terminServis.findByStomatologId(id);
            return ResponseEntity.ok(termini);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<TerminDto> getById(@PathVariable Long id) {
        try {
            TerminDto termin = terminServis.findById(id);
            return ResponseEntity.ok(termin);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            terminServis.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<TerminDto> update(@PathVariable Long id, @RequestBody TerminDto dto) {
    try {
        TerminDto updated = terminServis.update(id, dto);
        return ResponseEntity.ok(updated);
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
    }
}

}
