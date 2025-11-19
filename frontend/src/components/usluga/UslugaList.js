import React, { useEffect, useState } from "react";
import UslugaService from "./UslugaService";
import UslugaForm from "./UslugaForm";
import "./UslugaList.css";

export default function UslugaList() {
  const [usluge, setUsluge] = useState([]);
  const [editingUsluga, setEditingUsluga] = useState(null);
  const [adding, setAdding] = useState(false);
  const [keyword, setKeyword] = useState("");

  const loadUsluge = () => {
    UslugaService.getAll()
      .then((res) => setUsluge(res.data))
      .catch((err) => console.error("Greška pri učitavanju usluga:", err));
  };

  useEffect(() => {
    loadUsluge();
  }, []);

  const handleDelete = async (id) => {
    if (!window.confirm("Da li ste sigurni da želite da obrišete uslugu?")) return;
    try {
      await UslugaService.delete(id);
      loadUsluge();
    } catch (err) {
      if (err.response && err.response.data) {
        alert(err.response.data);
      } else {
        alert("❌ Ne možete obrisati uslugu koja se koristi u terminu.");
      }
      console.error("Greška pri brisanju:", err);
    }
  };

  const handleSearch = async () => {
    if (!keyword.trim()) {
      loadUsluge();
    } else {
      try {
        const res = await UslugaService.search(keyword);
        setUsluge(res.data);
      } catch (err) {
        console.error("Greška pri pretrazi:", err);
      }
    }
  };

  const openAddForm = () => {
    setEditingUsluga(null);
    setAdding(true);
  };

  const openEditForm = (u) => {
    setEditingUsluga(u);
    setAdding(false);
  };

  const closeForm = () => {
    setAdding(false);
    setEditingUsluga(null);
    loadUsluge();
  };

  return (
    <div className="pacijent-container">
      <h2>💼 Spisak usluga</h2>

      <div className="search-box">
        <input
          type="text"
          placeholder="Pretraži po nazivu..."
          value={keyword}
          onChange={(e) => setKeyword(e.target.value)}
          onKeyDown={(e) => {
            if (e.key === "Enter") handleSearch();
          }}
        />
        <button onClick={handleSearch}>Pretraži</button>
        <button className="add-btn" onClick={openAddForm}>
          ➕ Dodaj uslugu
        </button>
      </div>

      <table className="pacijent-table">
        <thead>
          <tr>
            <th>Naziv</th>
            <th>Opis</th>
            <th>Cena (RSD)</th>
            <th>Akcije</th>
          </tr>
        </thead>
        <tbody>
          {usluge.length > 0 ? (
            usluge.map((u) => (
              <tr key={u.uslugaID}>
                <td>{u.naziv}</td>
                <td>{u.opis || "-"}</td>
                <td>{u.cena ? `${u.cena} RSD` : "-"}</td>
                <td className="table-actions">
                  <button className="edit-btn" onClick={() => openEditForm(u)}>✏️</button>
                  <button className="delete-btn" onClick={() => handleDelete(u.uslugaID)}>🗑️</button>
                </td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan="4">Nema unetih usluga.</td>
            </tr>
          )}
        </tbody>
      </table>

      {(adding || editingUsluga) && (
        <div className="form-overlay" onClick={closeForm}>
          <div className="form-card" onClick={(e) => e.stopPropagation()}>
            <button className="close-btn" onClick={closeForm}>×</button>
            <UslugaForm
              initialData={editingUsluga}
              onSaved={closeForm}
              onCancel={closeForm}
            />
          </div>
        </div>
      )}
    </div>
  );
}
