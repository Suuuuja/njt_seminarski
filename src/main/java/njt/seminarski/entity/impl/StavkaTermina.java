/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package njt.seminarski.entity.impl;

import jakarta.persistence.*;

/**
 *
 * @author Korisnik
 */
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "stavka_termina")
public class StavkaTermina {

    @EmbeddedId
    private StavkaKey id = new StavkaKey();

    @Column(nullable = false)
    private Integer kolicina;

    @Column(nullable = false)
    private Double iznos;

    @MapsId("terminId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "termin_id")
    private Termin termin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usluga_id", nullable = false)
    private Usluga usluga;

    // --- GETTERI I SETTERI ---
    public StavkaKey getId() {
        return id;
    }

    public void setId(StavkaKey id) {
        this.id = id;
    }

    public Integer getKolicina() {
        return kolicina;
    }

    public void setKolicina(Integer kolicina) {
        this.kolicina = kolicina;
    }
//public void setKolicina(Integer kolicina) {
//    this.kolicina = kolicina;
//    if (usluga != null && kolicina != null) {
//        this.iznos = usluga.getCena() * kolicina;
//    }
//}
    public Double getIznos() {
        return iznos;
    }

    public void setIznos(Double iznos) {
        this.iznos = iznos;
    }

    public Termin getTermin() {
        return termin;
    }

    public void setTermin(Termin termin) {
        this.termin = termin;
    }

    public Usluga getUsluga() {
        return usluga;
    }

    public void setUsluga(Usluga usluga) {
        this.usluga = usluga;
    }

    // --- EMBEDDED KEY ---
    @Embeddable
    public static class StavkaKey implements Serializable {
        @Column(name = "rb")
        private Integer rb;

        @Column(name = "termin_id")
        private Long terminId;

        public StavkaKey() {}

        public StavkaKey(Integer rb, Long terminId) {
            this.rb = rb;
            this.terminId = terminId;
        }

        public Integer getRb() {
            return rb;
        }

        public void setRb(Integer rb) {
            this.rb = rb;
        }

        public Long getTerminId() {
            return terminId;
        }

        public void setTerminId(Long terminId) {
            this.terminId = terminId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof StavkaKey)) return false;
            StavkaKey that = (StavkaKey) o;
            return Objects.equals(rb, that.rb) && Objects.equals(terminId, that.terminId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(rb, terminId);
        }
    }
}
