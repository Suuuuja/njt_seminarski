/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.dto.impl;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import njt.seminarski.dto.Dto;

public class PacijentDto implements Dto {

    private Long pacijentID;

    @NotEmpty(message = "Ime je obavezno.")
    @Size(min = 2, max = 50, message = "Ime mora imati između 2 i 50 karaktera.")
    private String ime;

    @NotEmpty(message = "Prezime je obavezno.")
    @Size(min = 2, max = 50, message = "Prezime mora imati između 2 i 50 karaktera.")
    private String prezime;

    @NotEmpty(message = "Telefon je obavezan.")
    private String telefon;

    @Email(message = "Email nije ispravan format.")
    private String email;

    @NotNull(message = "Mesto je obavezno.")
    private Long mestoId;
    private String mestoNaziv;

    public PacijentDto() {
    }

    public PacijentDto(Long pacijentID, String ime, String prezime, String telefon, String email, Long mestoId) {
        this.pacijentID = pacijentID;
        this.ime = ime;
        this.prezime = prezime;
        this.telefon = telefon;
        this.email = email;
        this.mestoId = mestoId;
    }

    public PacijentDto(Long pacijentID, String ime, String prezime, String telefon, String email, Long mestoId, String mestoNaziv) {
        this.pacijentID = pacijentID;
        this.ime = ime;
        this.prezime = prezime;
        this.telefon = telefon;
        this.email = email;
        this.mestoId = mestoId;
        this.mestoNaziv = mestoNaziv;
    }

    public String getMestoNaziv() {
        return mestoNaziv;
    }

    public void setMestoNaziv(String mestoNaziv) {
        this.mestoNaziv = mestoNaziv;
    }

    public Long getPacijentID() {
        return pacijentID;
    }

    public void setPacijentID(Long pacijentID) {
        this.pacijentID = pacijentID;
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

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getMestoId() {
        return mestoId;
    }

    public void setMestoId(Long mestoId) {
        this.mestoId = mestoId;
    }
}


