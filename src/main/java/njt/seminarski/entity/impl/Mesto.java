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
@Table(name="mesta")
public class Mesto implements MyEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mestoID;

    private String naziv;

    public Mesto() {
    }

    // Konstruktor bez argumenata (obavezan za JPA)
    public Mesto(Long mestoId) {
    this.mestoID=mestoId;
    }

    public Mesto(Long mestoID, String naziv) {
        this.mestoID = mestoID;
        this.naziv = naziv;
    }
    
    // Getteri i setteri
    public Long getMestoID() {
        return mestoID;
    }

    public void setMestoID(Long mestoID) {
        this.mestoID = mestoID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }
}
