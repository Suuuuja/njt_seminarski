import React, { useState } from "react";
import AuthService from "./AuthService";
import "./LoginForm.css";

export default function LoginForm({ onLoginSuccess }) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    if (!username || !password) {
      setError("Unesite korisničko ime i lozinku.");
      return;
    }

    try {
      const res = await AuthService.login({ username, password });
      alert(res.data.message); // prikazujemo poruku "Uspešna prijava!"
      onLoginSuccess(res.data.stomatolog); // prosleđujemo podatke o stomatologu parent komponenti
    } catch (err) {
      console.error(err);
      setError("Pogrešno korisničko ime ili lozinka.");
    }
  };

  return (
    <div className="login-container">
      <h2>Prijava stomatologa</h2>
      <form onSubmit={handleSubmit}>
        <div>
          <label>Korisničko ime</label><br />
          <input
            value={username}
            onChange={(e) => setUsername(e.target.value)}
            placeholder="Unesite korisničko ime"
          />
        </div>
        <div>
          <label>Lozinka</label><br />
          <input
            type="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            placeholder="Unesite lozinku"
          />
        </div>
        {error && <div style={{ color: "crimson" }}>{error}</div>}
        <button type="submit">Prijavi se</button>
      </form>
    </div>
  );
}
