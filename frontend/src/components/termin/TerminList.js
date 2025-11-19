import React, { useState, useEffect } from "react";
import api from "../../api";
import TerminForm from "./TerminForm";
import "./TerminList.css";

export default function TerminList() {
  const [termini, setTermini] = useState([]);
  const [search, setSearch] = useState("");
  const [filtered, setFiltered] = useState([]);
  const [selectedRow, setSelectedRow] = useState(null);
  const [selectedTermin, setSelectedTermin] = useState(null);
  const [showModal, setShowModal] = useState(false);

  useEffect(() => {
    fetchData();
  }, []);

  const fetchData = async () => {
    try {
      //const res = await api.get("/termini");
      const s = JSON.parse(localStorage.getItem("ulogovaniStomatolog"));
      const res = await api.get(`/termini/stomatolog/${s.stomatologID}`);
      setTermini(res.data);
      setFiltered(res.data);
    } catch (err) {
      console.error("❌ Greška pri učitavanju termina:", err);
    }
  };

  const handleSearch = () => {
    if (!search.trim()) {
      setFiltered(termini);
      return;
    }

    const filteredList = termini.filter((t) => {
      const imePrezime = `${t.pacijentIme || ""} ${t.pacijentPrezime || ""}`.toLowerCase();
      return imePrezime.includes(search.toLowerCase());
    });
    setFiltered(filteredList);
  };

  // ✅ Klik na red (toggle selekcije)
  const handleRowClick = (index, termin) => {
    if (selectedRow === index) {
      setSelectedRow(null);
      setSelectedTermin(null);
    } else {
      setSelectedRow(index);
      setSelectedTermin(termin);
    }
  };

  const handleDetaljiClick = () => {
    if (!selectedTermin) {
      alert("Izaberite termin iz tabele!");
      return;
    }
    setShowModal(true);
  };

  const closeModal = () => {
    setShowModal(false);
    setSelectedTermin(null);
    fetchData();
  };

  return (
    <div className="termin-list-container">
      <h2>Pretraga termina</h2>

      <div className="search-bar">
        <input
          type="text"
          placeholder="Pretraži po imenu pacijenta..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
        <button onClick={handleSearch}>Pretraži</button>
      </div>

      <table className="termin-table">
        <thead>
          <tr>
            <th>Pacijent</th>
            <th>Datum i vreme</th>
            <th>Opis</th>
            <th>Ukupna vrednost</th>
          </tr>
        </thead>
        <tbody>
          {filtered.length > 0 ? (
            filtered.map((t, index) => (
              <tr
                key={t.terminID}
                className={selectedRow === index ? "selected-row" : ""}
                onClick={() => handleRowClick(index, t)}
              >
                <td>
                  {t.pacijentIme && t.pacijentPrezime
                    ? `${t.pacijentIme} ${t.pacijentPrezime}`
                    : "Nepoznat"}
                </td>
                <td>
                  {t.datumVreme
                    ? t.datumVreme.replace("T", " ").substring(0, 16)
                    : ""}
                </td>
                <td>{t.opis}</td>
                <td>{t.ukupnaVrednost} din</td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan="4">Nema rezultata pretrage.</td>
            </tr>
          )}
        </tbody>
      </table>

      <div className="termin-buttons">
        <button onClick={handleDetaljiClick}>Detalji</button>
      </div>

      {/* 🔹 POPUP za detalje */}
      {showModal && (
        <div className="modal-overlay">
          <div className="modal-content">
            <TerminForm
              existingTermin={selectedTermin}
              isEditing={true}
              onClose={closeModal}
            />
          </div>
        </div>
      )}
    </div>
  );
}
