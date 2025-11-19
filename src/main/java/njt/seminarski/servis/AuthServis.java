/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.servis;

import njt.seminarski.dto.impl.AuthResponse;
import njt.seminarski.dto.impl.LoginRequest;
import njt.seminarski.dto.impl.StomatologDto;
import njt.seminarski.entity.impl.Stomatolog;
import njt.seminarski.mappper.impl.StomatologMapper;
import njt.seminarski.repository.impl.StomatologRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @author Korisnik
 */


@Service
public class AuthServis {

    private final StomatologRepository stomatologRepository;
    private final StomatologMapper stomatologMapper;

    public AuthServis(StomatologRepository stomatologRepository, StomatologMapper stomatologMapper) {
        this.stomatologRepository = stomatologRepository;
        this.stomatologMapper = stomatologMapper;
    }

    public AuthResponse login(LoginRequest request) throws Exception {
           
       Stomatolog stomatolog = stomatologRepository.findByUsername(request.getUsername());
        if (stomatolog == null) {
            throw new Exception("Korisničko ime ne postoji!");
        }
        if (!stomatolog.getPassword().equals(request.getPassword())) {
            throw new Exception("Pogrešna lozinka!");
        }

        StomatologDto dto = stomatologMapper.toDto(stomatolog);
        return new AuthResponse("Uspešna prijava!", dto);
    }
    
}

