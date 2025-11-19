/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.entity.impl;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import njt.seminarski.entity.MyEntity;

/**
 *
 * @author Korisnik
 */
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(
    name = "usluga",
    uniqueConstraints = @UniqueConstraint(columnNames = {"naziv"})
)
public class Usluga implements MyEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long uslugaID;

    @Column(nullable = false)
    private String naziv;
    
    private String opis;

    @Column(nullable = false)
    private Double cena;

   
    // Veza sa stavkama termina
    @OneToMany(mappedBy = "usluga", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StavkaTermina> stavke;

    // getteri i setteri
    public Long getUslugaID() {
        return uslugaID;
    }

    public void setUslugaID(Long uslugaID) {
        this.uslugaID = uslugaID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public Double getCena() {
        return cena;
    }

    public void setCena(Double cena) {
        this.cena = cena;
    }

    public List<StavkaTermina> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaTermina> stavke) {
        this.stavke = stavke;
    }
}
