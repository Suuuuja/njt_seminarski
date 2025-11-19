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
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import njt.seminarski.dto.impl.MestoDto;
import njt.seminarski.servis.MestoServis;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mesta")
@CrossOrigin(origins = "*")
//@CrossOrigin(origins = "http://localhost:3000")
public class MestoController {

    private final MestoServis mestoServis;

    public MestoController(MestoServis mestoServis) {
        this.mestoServis = mestoServis;
    }

    @GetMapping
    @Operation(summary = "Prikazuje sva mesta.")
    @ApiResponse(
            responseCode = "200",
            content = @Content(
                    schema = @Schema(implementation = MestoDto.class),
                    mediaType = "application/json"
            )
    )
    public ResponseEntity<List<MestoDto>> getAll() {
        return new ResponseEntity<>(mestoServis.findAll(), HttpStatus.OK);
    }
}
