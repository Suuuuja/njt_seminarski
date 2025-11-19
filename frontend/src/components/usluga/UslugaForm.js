import React, { useEffect, useState } from "react";
import UslugaService from "./UslugaService";

export default function UslugaForm({ initialData, onSaved, onCancel }) {

  const [form, setForm] = useState({
    naziv: "",
    opis: "",
    cena: "",
  });

 
  useEffect(() => {
    if (initialData) {
      setForm({
        naziv: initialData.naziv || "",
        opis: initialData.opis || "",
        cena: initialData.cena || "",
      });
    }
  }, [initialData]);

 
  const setField = (key, value) => {
    setForm((prev) => ({ ...prev, [key]: value }));
  };


  const submit = async (e) => {
    e.preventDefault();

   
    if (!form.naziv || !form.cena) {
      alert("Naziv i cena su obavezni!");
      return;
    }

    try {
      
      if (initialData && initialData.uslugaID) {
        await UslugaService.update(initialData.uslugaID, form);
        alert("Usluga uspešno izmenjena!");
      } else {
       
        await UslugaService.create(form);
        alert("Nova usluga uspešno dodata!");
      }

     
      onSaved();
    } catch (err) {
      console.error("Greška pri čuvanju usluge:", err);

     
      if (
        err.response?.status === 400 &&
        err.response?.data?.includes("postoji")
      ) {
        alert("⚠️ Usluga sa ovim nazivom već postoji!");
      } else {
        alert("❌ Došlo je do greške pri čuvanju usluge.");
      }
    }
  };

  return (
    <form onSubmit={submit}>
      <h3>{initialData ? "Izmeni uslugu" : "Dodaj novu uslugu"}</h3>

      <div>
        <label>Naziv*</label>
        <input
          value={form.naziv}
          onChange={(e) => setField("naziv", e.target.value)}
        />
      </div>

      <div>
        <label>Opis</label>
        <textarea
          value={form.opis}
          onChange={(e) => setField("opis", e.target.value)}
          rows="3"
        />
      </div>

      <div>
        <label>Cena (RSD)*</label>
        <input
          type="number"
          step="0.01"
          value={form.cena}
          onChange={(e) => setField("cena", e.target.value)}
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


