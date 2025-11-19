/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.dto.impl;

import njt.seminarski.dto.Dto;

/**
 *
 * @author Korisnik
 */


public class StomatologDto implements Dto {
    private Long stomatologID;
    private String ime;
    private String prezime;
    private String username;
    private String email;

    public StomatologDto() {}

    public StomatologDto(Long stomatologID, String ime, String prezime, String username, String email) {
        this.stomatologID = stomatologID;
        this.ime = ime;
        this.prezime = prezime;
        this.username = username;
        this.email = email;
    }

    public Long getStomatologID() {
        return stomatologID;
    }

    public void setStomatologID(Long stomatologID) {
        this.stomatologID = stomatologID;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

