import api from "../../apiAuth";
import "./Login.css";
import React, { useState } from "react";

export default function Login() {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    try {
      const res = await api.post("/login", { username, password });
      const s = res.data.stomatolog;

      // ✅ Sačuvaj u localStorage
      localStorage.setItem("ulogovaniStomatolog", JSON.stringify(s));

      alert(`✅ Uspešna prijava!\nDobrodošli, ${s.ime} ${s.prezime}`);

      // ✅ Preusmeri i osveži da se navbar prikaže
      window.location.href = "/termin/kreiraj";
    } catch (err) {
      console.error(err);
      setError("❌ Pogrešno korisničko ime ili lozinka");
    }
  };

  return (
    <div className="login-page">
      <form className="login-card" onSubmit={handleSubmit}>
        <h2>Prijava stomatologa</h2>
        <input
          placeholder="Korisničko ime"
          value={username}
          onChange={(e) => setUsername(e.target.value)}
        />
        <input
          placeholder="Lozinka"
          type="password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />
        {error && <p className="error-text">{error}</p>}
        <button className="btn-login">Prijavi se</button>
      </form>
    </div>
  );
}
