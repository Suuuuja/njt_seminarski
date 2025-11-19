import React, { useState } from "react";
import api from "../../api";
import "./TerminModal.css";
import TerminForm from "./TerminForm";

export default function TerminModal({ termin, onClose, onUpdated }) {
  const [loading, setLoading] = useState(false);

  const handleDelete = async () => {
    if (window.confirm("Da li sigurno želite da obrišete termin?")) {
      try {
        setLoading(true);
        await api.delete(`/termini/${termin.terminID}`);
        alert("✅ Termin uspešno obrisan!");
        onUpdated();
        onClose();
      } catch (err) {
        console.error(err);
        alert("❌ Greška pri brisanju termina!");
      } finally {
        setLoading(false);
      }
    }
  };

  return (
    <div className="modal-overlay">
      <div className="modal-content">
        <h3>Detalji termina #{termin.terminID}</h3>
        <TerminForm existingTermin={termin} isEditing={true} />
        <div className="modal-buttons">
          <button className="btn-secondary" onClick={onClose}>Zatvori</button>
          <button className="btn-delete" onClick={handleDelete} disabled={loading}>
            Obriši
          </button>
        </div>
      </div>
    </div>
  );
}
