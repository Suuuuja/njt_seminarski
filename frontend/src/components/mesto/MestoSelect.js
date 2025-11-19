import React, { useEffect, useState } from "react";
import MestoService from "./MestoService";

export default function MestoSelect({ value, onChange }) {
  const [mesta, setMesta] = useState([]);

  useEffect(() => {
    MestoService.getAll()
      .then((res) => {
        console.log("📥 Stigla mesta:", res.data); // samo za proveru
        setMesta(res.data);
      })
      .catch((err) => console.error("❌ Greška pri učitavanju mesta:", err));
  }, []);

  // ✅ Kad korisnik izabere mesto
  const handleChange = (e) => {
    const selectedValue = e.target.value;
    console.log("🏙️ Izabrano mesto:", selectedValue);
    onChange(selectedValue); // šaljemo string jer React <select> radi sa stringovima
  };

  return (
    <select value={value ?? ""} onChange={handleChange}>
      <option value="">— izaberi mesto —</option>
      {mesta.map((m) => (
        <option key={m.mestoId} value={m.mestoId}>
          {m.naziv}
        </option>
      ))}
    </select>
  );
}



