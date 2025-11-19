/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.entity.impl;

/**
 *
 * @author Korisnik
 */
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "termin")
public class Termin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long terminID;

    @Column(nullable = false)
    private LocalDateTime datumVreme;

    private String opis;

    @Column(nullable = false)
    private Double ukupnaVrednost = 0.0;

    @OneToMany(mappedBy = "termin", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StavkaTermina> stavke = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pacijent_id", nullable = false)
    private Pacijent pacijent;

    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stomatolog_id", nullable = false)
    private Stomatolog stomatolog;
    

    public void addStavka(StavkaTermina stavka) {
        // 1️⃣ postavi redni broj (rb)
        int sledeciRb = stavke.size() + 1;
        StavkaTermina.StavkaKey kljuc = new StavkaTermina.StavkaKey(sledeciRb, this.terminID);
        stavka.setId(kljuc);

        // 2️⃣ poveži termin i izračunaj iznos stavke
        stavka.setTermin(this);

        if (stavka.getUsluga() != null && stavka.getKolicina() != null) {
            double cena = stavka.getUsluga().getCena();
            stavka.setIznos(cena * stavka.getKolicina());
        } else {
            stavka.setIznos(0.0);
        }

        // 3️⃣ dodaj stavku
        stavke.add(stavka);

        // 4️⃣ ažuriraj ukupnu vrednost termina
        azurirajUkupanIznos();
    }

    public void removeStavka(StavkaTermina stavka) {
        stavke.remove(stavka);
        stavka.setTermin(null);

        // ponovo izračunaj redne brojeve
        int rb = 1;
        for (StavkaTermina s : stavke) {
            s.getId().setRb(rb++);
        }

        // ponovo izračunaj ukupnu vrednost
        azurirajUkupanIznos();
    }

    // --- PRIVATNA METODA ZA AŽURIRANJE UKUPNOG IZNOSA ---
    private void azurirajUkupanIznos() {
        this.ukupnaVrednost = stavke.stream()
                .mapToDouble(StavkaTermina::getIznos)
                .sum();
    }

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

    public List<StavkaTermina> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaTermina> stavke) {
        this.stavke = stavke;
        azurirajUkupanIznos(); // ako se postavlja lista ručno
    }

    public Pacijent getPacijent() {
        return pacijent;
    }

    public void setPacijent(Pacijent pacijent) {
        this.pacijent = pacijent;
    }

    public Stomatolog getStomatolog() {
        return stomatolog;
    }

    public void setStomatolog(Stomatolog stomatolog) {
        this.stomatolog = stomatolog;
    }

    public Termin() {
    }
    
}
