import React, { useState, useEffect } from "react";
import api from "../../api";
import "./TerminForm.css";

export default function TerminForm({
  existingTermin = null,
  isEditing = false,
  onClose,
}) {
  const [opis, setOpis] = useState("");
  const [datum, setDatum] = useState("");
  const [ukupanIznos, setUkupanIznos] = useState(0);
  const [stavke, setStavke] = useState([]);
  const [usluge, setUsluge] = useState([]);
  const [pacijenti, setPacijenti] = useState([]);
  const [selectedPacijent, setSelectedPacijent] = useState("");
  const [selectedUsluga, setSelectedUsluga] = useState("");
  const [kolicina, setKolicina] = useState(1);
  const [selectedRow, setSelectedRow] = useState(null);
  const [ulogovani, setUlogovani] = useState(null);

  // 🔹 Učitavanje pacijenata i usluga
  useEffect(() => {
    const fetchData = async () => {
      try {
        const [pacijentiRes, uslugeRes] = await Promise.all([
          api.get("/pacijenti"),
          api.get("/usluge"),
        ]);
        setPacijenti(pacijentiRes.data);
        setUsluge(uslugeRes.data);
      } catch (err) {
        console.error("Greška pri učitavanju:", err);
      }
    };
    fetchData();

    const s = JSON.parse(localStorage.getItem("ulogovaniStomatolog"));
    if (s) setUlogovani(s);
  }, []);

  // 🔹 Popuni formu ako se radi o izmeni postojećeg termina
  useEffect(() => {
    if (existingTermin) {
      setOpis(existingTermin.opis || "");
      if (existingTermin.datumVreme) {
        const d = new Date(existingTermin.datumVreme);
        setDatum(
          new Date(d.getTime() - d.getTimezoneOffset() * 60000)
            .toISOString()
            .slice(0, 16)
        );
      }
      setUkupanIznos(existingTermin.ukupnaVrednost || 0);
      setSelectedPacijent(existingTermin.pacijentId || "");
      setStavke(existingTermin.stavke || []);
    }
  }, [existingTermin]);

  // ⛔ Zabrana kreiranja termina u prošlosti
  const handleDateChange = (e) => {
    const newDate = new Date(e.target.value);
    const now = new Date();
    if (newDate < now) {
      alert("❌ Ne možete zakazati termin u prošlosti!");
      return;
    }
    setDatum(e.target.value);
  };

  // 🔹 Dodaj stavku u termin
  const handleAddStavka = () => {
    if (!selectedUsluga) return alert("Izaberite uslugu!");
    const uslugaObj = usluge.find(
      (u) => u.uslugaID === parseInt(selectedUsluga)
    );
    if (!uslugaObj) return;

    const existing = stavke.find(
      (s) => s.usluga.uslugaID === uslugaObj.uslugaID
    );
    let updated;
    if (existing) {
      updated = stavke.map((s) =>
        s.usluga.uslugaID === uslugaObj.uslugaID
          ? {
              ...s,
              kolicina: s.kolicina + kolicina,
              iznos: (s.kolicina + kolicina) * uslugaObj.cena,
            }
          : s
      );
    } else {
      updated = [
        ...stavke,
        {
          usluga: uslugaObj,
          kolicina,
          iznos: uslugaObj.cena * kolicina,
        },
      ];
    }
    setStavke(updated);
    setUkupanIznos(updated.reduce((acc, s) => acc + s.iznos, 0));
    setSelectedUsluga("");
    setKolicina(1);
  };

  const handleRowClick = (index) =>
    setSelectedRow(index === selectedRow ? null : index);

  const handleDeleteStavka = () => {
    if (selectedRow === null) return alert("Izaberite stavku!");
    const updated = stavke.filter((_, i) => i !== selectedRow);
    setStavke(updated);
    setUkupanIznos(updated.reduce((acc, s) => acc + s.iznos, 0));
    setSelectedRow(null);
  };

  // 🔹 Kreiranje novog termina
  const handleSaveTermin = async () => {
    try {
      if (!selectedPacijent || !datum || stavke.length === 0) {
        alert("Popunite sve obavezne podatke!");
        return;
      }

      const payload = {
        datumVreme: datum + ":00",
        opis,
        ukupnaVrednost: ukupanIznos,
        pacijentId: parseInt(selectedPacijent),
        stomatologId: ulogovani?.stomatologID || 1,
        stavke: stavke.map((s, i) => ({
          rb: i,
          kolicina: s.kolicina,
          iznos: s.iznos,
          usluga: s.usluga,
        })),
      };

      await api.post("/termini", payload);
      alert("✅ Termin uspešno sačuvan!");
      setOpis("");
      setDatum("");
      setUkupanIznos(0);
      setStavke([]);
    } catch (err) {
      console.error(err);
      alert("❌ Greška pri čuvanju termina!");
    }
  };

  // 🔹 Izmena termina
  const handleUpdateTermin = async () => {
    if (stavke.length === 0)
      return alert("Termin mora imati bar jednu stavku!");
    try {
      const payload = {
        terminID: existingTermin?.terminID,
        datumVreme: datum + ":00",
        opis,
        ukupnaVrednost: ukupanIznos,
        pacijentId: parseInt(selectedPacijent),
        stomatologId: ulogovani?.stomatologID || 1,
        stavke,
      };
      await api.put(`/termini/${existingTermin.terminID}`, payload);
      alert("✅ Termin uspešno izmenjen!");
      onClose();
    } catch {
      alert("❌ Greška pri izmeni termina!");
    }
  };

  const handleDeleteTermin = async () => {
    if (!window.confirm("Da li ste sigurni?")) return;
    try {
      await api.delete(`/termini/${existingTermin.terminID}`);
      alert("🗑️ Termin obrisan!");
      onClose();
    } catch {
      alert("❌ Greška pri brisanju!");
    }
  };

  return (
    <div className="termin-container popup">
      {isEditing && (
        <button className="cancel-top-btn" onClick={onClose}>
          ✖ Odustani
        </button>
      )}

      <h2>{isEditing ? "Detalji termina" : "Unos termina"}</h2>

      <div className="termin-form">
        <div className="form-group">
          <label>Pacijent:</label>
          <select
            value={selectedPacijent}
            onChange={(e) => setSelectedPacijent(e.target.value)}
            disabled={isEditing}
          >
            <option value="">-- Izaberite pacijenta --</option>
            {pacijenti.map((p) => (
              <option key={p.pacijentID} value={p.pacijentID}>
                {p.ime} {p.prezime}
              </option>
            ))}
          </select>
        </div>

        <div className="form-group">
          <label>Datum i vreme:</label>
          <input
            type="datetime-local"
            value={datum}
            onChange={handleDateChange}
          />
        </div>

        <div className="form-group">
          <label>Opis:</label>
          <textarea
            value={opis}
            onChange={(e) => setOpis(e.target.value)}
            rows="3"
          />
        </div>

        <div className="form-group">
          <label>Ukupan iznos:</label>
          <input type="text" value={ukupanIznos} readOnly />
        </div>

        <h3>Stavke termina</h3>
        <div className="form-group">
          <label>Usluga:</label>
          <select
            value={selectedUsluga}
            onChange={(e) => setSelectedUsluga(e.target.value)}
          >
            <option value="">-- Izaberite uslugu --</option>
            {usluge.map((u) => (
              <option key={u.uslugaID} value={u.uslugaID}>
                {u.naziv} ({u.cena} din)
              </option>
            ))}
          </select>
        </div>

        <div className="form-group">
          <label>Količina:</label>
          <input
            type="number"
            min="1"
            value={kolicina}
            onChange={(e) => setKolicina(parseInt(e.target.value))}
          />
        </div>

        <div className="buttons">
          <button onClick={handleAddStavka}>Dodaj stavku</button>
          <button onClick={handleDeleteStavka}>Obriši stavku</button>
        </div>

        <table className="stavke-table">
          <thead>
            <tr>
              <th>RB</th>
              <th>Usluga</th>
              <th>Količina</th>
              <th>Iznos</th>
            </tr>
          </thead>
          <tbody>
            {stavke.map((s, i) => (
              <tr
                key={i}
                className={selectedRow === i ? "selected-row" : ""}
                onClick={() => handleRowClick(i)}
              >
                <td>{i + 1}</td>
                <td>{s.usluga.naziv}</td>
                <td>{s.kolicina}</td>
                <td>{s.iznos}</td>
              </tr>
            ))}
          </tbody>
        </table>

        <div className="save-section">
          <button
            className="save-btn"
            onClick={isEditing ? handleUpdateTermin : handleSaveTermin}
          >
            {isEditing ? "Izmeni termin" : "Kreiraj termin"}
          </button>

          {isEditing && (
            <button className="delete-btn" onClick={handleDeleteTermin}>
              Obriši termin
            </button>
          )}
        </div>
      </div>
    </div>
  );
}
