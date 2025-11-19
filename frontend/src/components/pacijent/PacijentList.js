import React, { useEffect, useState } from "react";
import PacijentService from "./PacijentService";
import PacijentForm from "./PacijentForm";
import "./PacijentList.css";

export default function PacijentList() {
  const [pacijenti, setPacijenti] = useState([]);
  const [editingPacijent, setEditingPacijent] = useState(null);
  const [adding, setAdding] = useState(false);
  const [keyword, setKeyword] = useState("");

  const loadPacijenti = () => {
    PacijentService.getAll()
      .then((res) => setPacijenti(res.data))
      .catch((err) => console.error("Greška pri učitavanju:", err));
  };

  useEffect(() => {
    loadPacijenti();
  }, []);

  const handleDelete = async (id) => {
  if (!window.confirm("Da li ste sigurni da želite da obrišete pacijenta?")) return;
  try {
    await PacijentService.delete(id);
    loadPacijenti();
  } catch (err) {
    if (err.response && err.response.data) {
      alert(err.response.data); // ✅ prikazuje tačnu poruku iz backend-a
    } else {
      alert("❌ Došlo je do greške prilikom brisanja pacijenta.");
    }
    console.error("Greška pri brisanju:", err);
  }
};


  const handleSearch = async () => {
    if (!keyword.trim()) {
      loadPacijenti();
    } else {
      try {
        const res = await PacijentService.search(keyword);
        setPacijenti(res.data);
      } catch (err) {
        console.error("Greška pri pretrazi:", err);
      }
    }
  };

  const openAddForm = () => {
    setEditingPacijent(null);
    setAdding(true);
  };

  const openEditForm = (p) => {
    setEditingPacijent(p);
    setAdding(false);
  };

  const closeForm = () => {
    setAdding(false);
    setEditingPacijent(null);
    loadPacijenti();
  };

  return (
    <div className="pacijent-container">
      <h2>🦷 Spisak pacijenata</h2>

      <div className="search-box">
        <input
          type="text"
          placeholder="Pretraži pacijenta..."
          value={keyword}
          onChange={(e) => setKeyword(e.target.value)}
          onKeyDown={(e) => {
            if (e.key === "Enter") handleSearch();
          }}
        />
        <button onClick={handleSearch}>Pretraži</button>
        <button className="add-btn" onClick={openAddForm}>
          ➕ Dodaj pacijenta
        </button>
      </div>

      <table className="pacijent-table">
        <thead>
          <tr>
            <th>Ime</th>
            <th>Prezime</th>
            <th>Telefon</th>
            <th>Email</th>
            <th>Mesto</th>
            <th>Akcije</th>
          </tr>
        </thead>
        <tbody>
          {pacijenti.length > 0 ? (
            pacijenti.map((p) => (
              <tr key={p.pacijentID}>
                <td>{p.ime}</td>
                <td>{p.prezime}</td>
                <td>{p.telefon}</td>
                <td>{p.email || "-"}</td>
                <td>{p.mestoNaziv || "-"}</td>
                <td className="table-actions">
                  <button className="edit-btn" onClick={() => openEditForm(p)}>✏️</button>
                  <button className="delete-btn" onClick={() => handleDelete(p.pacijentID)}>🗑️</button>
                </td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan="6">Nema pacijenata</td>
            </tr>
          )}
        </tbody>
      </table>

      {(adding || editingPacijent) && (
        <div className="form-overlay" onClick={closeForm}>
          <div className="form-card" onClick={(e) => e.stopPropagation()}>
            <button className="close-btn" onClick={closeForm}>×</button>
            <PacijentForm
              initialData={editingPacijent}
              onSaved={closeForm}
              onCancel={closeForm}
            />
          </div>
        </div>
      )}
    </div>
  );
}


