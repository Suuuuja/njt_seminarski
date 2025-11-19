/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.dto.impl;

/**
 *
 * @author Korisnik
 */
public class AuthResponse {
    private String message;
    private StomatologDto stomatolog;

    public AuthResponse() {}

    public AuthResponse(String message, StomatologDto stomatolog) {
        this.message = message;
        this.stomatolog = stomatolog;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public StomatologDto getStomatolog() {
        return stomatolog;
    }

    public void setStomatolog(StomatologDto stomatolog) {
        this.stomatolog = stomatolog;
    }
}

