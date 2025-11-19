import React from "react";
import {
  BrowserRouter as Router,
  Routes,
  Route,
  Link,
  Navigate,
  useLocation,
  useNavigate,
} from "react-router-dom";
import Login from "./components/auth/Login";
import PacijentList from "./components/pacijent/PacijentList";
import TerminForm from "./components/termin/TerminForm";
import TerminList from "./components/termin/TerminList";
import UslugaList from "./components/usluga/UslugaList";
import "./App.css";

function Navbar() {
  const navigate = useNavigate();
  const ulogovani = localStorage.getItem("ulogovaniStomatolog");

  const handleLogout = () => {
    if (window.confirm("Da li želite da se odjavite?")) {
      localStorage.removeItem("ulogovaniStomatolog");
      navigate("/login");
      window.location.reload();
    }
  };

  if (!ulogovani) return null;

  return (
    <nav className="navbar">
      <div className="nav-left">🦷 Stomatološka ordinacija</div>
      <ul className="nav-links">
        <li><Link to="/pacijenti">Pacijenti</Link></li>
        <li><Link to="/usluge">Usluge</Link></li>

        <li className="dropdown">
          <span className="dropdown-toggle">Termini ▼</span>
          <ul className="dropdown-menu">
            <li><Link to="/termin/kreiraj">Kreiraj termin</Link></li>
            <li><Link to="/termin/pretraga">Pretraga termina</Link></li>
          </ul>
        </li>

        <li>
          <button className="logout-btn" onClick={handleLogout}>Odjava</button>
        </li>
      </ul>
    </nav>
  );
}

function ProtectedRoute({ element }) {
  const ulogovani = localStorage.getItem("ulogovaniStomatolog");
  return ulogovani ? element : <Navigate to="/login" replace />;
}


function AppContent() {
  const location = useLocation();
  const isLoginPage = location.pathname === "/login";

  return (
    <>
      {!isLoginPage && <Navbar />}

      <div className="main-container">
        <Routes>
          <Route path="/login" element={<Login />} />
          <Route path="/pacijenti" element={<ProtectedRoute element={<PacijentList />} />} />
          <Route path="/usluge" element={<ProtectedRoute element={<UslugaList />} />} />
          <Route path="/termin/kreiraj" element={<ProtectedRoute element={<TerminForm />} />} />
          <Route path="/termin/pretraga" element={<ProtectedRoute element={<TerminList />} />} />
          <Route path="/" element={<Navigate to="/login" replace />} />
        </Routes>
      </div>
    </>
  );
}

export default function App() {
  return (
    <Router>
      <AppContent />
    </Router>
  );
}
