/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.dto.impl;

/**
 *
 * @author Korisnik
 */
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class TerminDto {

    private Long terminID;
    private LocalDateTime datumVreme;
    private String opis;
    private Double ukupnaVrednost;

    // 🔹 ID-jevi za vezu (frontend samo šalje ID pacijenta i stomatologa)
    private Long pacijentId;
    private Long stomatologId;
    private String pacijentIme;
    private String pacijentPrezime;

    // 🔹 Lista stavki termina
    private List<StavkaDto> stavke = new ArrayList<>();

    // --- GETTERI I SETTERI ---
    public Long getTerminID() {
        return terminID;
    }

    public void setTerminID(Long terminID) {
        this.terminID = terminID;
    }

    public LocalDateTime getDatumVreme() {
        return datumVreme;
    }

    public void setDatumVreme(LocalDateTime datumVreme) {
        this.datumVreme = datumVreme;
    }

    

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public Double getUkupnaVrednost() {
        return ukupnaVrednost;
    }

    public void setUkupnaVrednost(Double ukupnaVrednost) {
        this.ukupnaVrednost = ukupnaVrednost;
    }

    public Long getPacijentId() {
        return pacijentId;
    }

    public void setPacijentId(Long pacijentId) {
        this.pacijentId = pacijentId;
    }

    public Long getStomatologId() {
        return stomatologId;
    }

    public void setStomatologId(Long stomatologId) {
        this.stomatologId = stomatologId;
    }

    public List<StavkaDto> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaDto> stavke) {
        this.stavke = stavke;
    }

    public String getPacijentIme() {
        return pacijentIme;
    }

    public void setPacijentIme(String pacijentIme) {
        this.pacijentIme = pacijentIme;
    }

    public String getPacijentPrezime() {
        return pacijentPrezime;
    }

    public void setPacijentPrezime(String pacijentPrezime) {
        this.pacijentPrezime = pacijentPrezime;
    }
    
}

