/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.dto.impl;

/**
 *
 * @author Korisnik
 */
public class StavkaDto {
    private Integer rb;
    private Integer kolicina;
    private Double iznos;
    private UslugaDto usluga;

    // getteri i setteri
    public Integer getRb() {
        return rb;
    }

    public void setRb(Integer rb) {
        this.rb = rb;
    }

    public Integer getKolicina() {
        return kolicina;
    }

    public void setKolicina(Integer kolicina) {
        this.kolicina = kolicina;
    }

    public Double getIznos() {
        return iznos;
    }

    public void setIznos(Double iznos) {
        this.iznos = iznos;
    }

    public UslugaDto getUsluga() {
        return usluga;
    }

    public void setUsluga(UslugaDto usluga) {
        this.usluga = usluga;
    }
}
