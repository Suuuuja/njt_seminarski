/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.entity.impl;

import jakarta.persistence.*;
import njt.seminarski.entity.MyEntity;

/**
 *
 * @author Korisnik
 */


@Entity
@Table(name="pacijenti")
public class Pacijent implements MyEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pacijentID;

    private String ime;
    private String prezime;
    private String telefon;
    private String email;

    @ManyToOne
    @JoinColumn(name = "mesto_id")
    private Mesto mesto;

    // Konstruktori
    public Pacijent() {}

    public Pacijent(Long pacijentID, String ime, String prezime, String telefon, String email, Mesto mesto) {
        this.pacijentID = pacijentID;
        this.ime = ime;
        this.prezime = prezime;
        this.telefon = telefon;
        this.email = email;
        this.mesto = mesto;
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

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }
    

   
}

