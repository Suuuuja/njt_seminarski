import React, { useEffect, useState } from "react";
import PacijentService from "./PacijentService";
import MestoSelect from "../mesto/MestoSelect";

export default function PacijentForm({ initialData, onSaved, onCancel }) {
  const [form, setForm] = useState({
    ime: "",
    prezime: "",
    telefon: "",
    email: "",
    mestoId: "",
  });

  useEffect(() => {
    if (initialData) {
      setForm({
        ime: initialData.ime || "",
        prezime: initialData.prezime || "",
        telefon: initialData.telefon || "",
        email: initialData.email || "",
        mestoId: initialData.mestoId || "",
      });
    }
  }, [initialData]);

  const setField = (k, v) => setForm((prev) => ({ ...prev, [k]: v }));

  const submit = async (e) => {
    e.preventDefault();

    if (!form.ime || !form.prezime || !form.telefon || !form.mestoId) {
      alert("❌ Popunite obavezna polja!");
      return;
    }

    try {
      if (initialData && initialData.pacijentID) {
        await PacijentService.update(initialData.pacijentID, form);
      } else {
        await PacijentService.create(form);
      }

      onSaved();
    } catch (err) {
      console.error("Greška pri čuvanju pacijenta:", err);

      // 🔹 hvata i poruke koje dolaze iz ResponseStatusException
      let message = "❌ Neuspelo čuvanje pacijenta.";
      if (err.response?.data) {
        if (typeof err.response.data === "string") {
          message = err.response.data;
        } else if (err.response.data.message) {
          message = err.response.data.message;
        }
      }

      alert("⚠️ " + message);
    }
  };

  return (
    <form onSubmit={submit}>
      <h3>{initialData ? "Izmeni pacijenta" : "Dodaj pacijenta"}</h3>

      <div>
        <label>Ime*</label>
        <input
          value={form.ime}
          onChange={(e) => setField("ime", e.target.value)}
        />
      </div>

      <div>
        <label>Prezime*</label>
        <input
          value={form.prezime}
          onChange={(e) => setField("prezime", e.target.value)}
        />
      </div>

      <div>
        <label>Telefon*</label>
        <input
          value={form.telefon}
          onChange={(e) => setField("telefon", e.target.value)}
        />
      </div>

      <div>
        <label>Email</label>
        <input
          type="email"
          value={form.email}
          onChange={(e) => setField("email", e.target.value)}
        />
      </div>

      <div>
        <label>Mesto*</label>
        <MestoSelect
          value={form.mestoId}
          onChange={(val) => setField("mestoId", val)}
        />
      </div>

      <div className="form-actions">
        <button type="submit" className="save-btn">Sačuvaj</button>
        <button type="button" className="cancel-btn" onClick={onCancel}>
          Otkaži
        </button>
      </div>
    </form>
  );
}
