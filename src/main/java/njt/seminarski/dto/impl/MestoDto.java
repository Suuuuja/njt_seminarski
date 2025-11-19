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


public class MestoDto implements Dto{

    private Long mestoID;
    private String naziv;

    public MestoDto() {}

    public MestoDto(Long mestoID, String naziv) {
        this.mestoID = mestoID;
        this.naziv = naziv;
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

    public Long getMestoId() {
        return mestoID;
    }
}
