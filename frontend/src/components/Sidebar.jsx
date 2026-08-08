import { NavLink, useNavigate } from "react-router-dom";

function Sidebar() {
  const navigate = useNavigate();

  const logout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("email");
    navigate("/");
  };

  return (
    <aside className="sidebar">
      <div className="sidebar-brand">
        <div className="brand-icon">IP</div>
        <div>
          <h2>InterviewPortal</h2>
          <span>HR Management</span>
        </div>
      </div>

      <nav>
        <NavLink to="/dashboard">Dashboard</NavLink>
        <NavLink to="/candidates">Candidates</NavLink>
        <NavLink to="/interviewers">Interviewers</NavLink>
        <NavLink to="/schedule">Schedule Interview</NavLink>
        <NavLink to="/interviews">Interviews</NavLink>
      </nav>

      <button className="logout-button" onClick={logout}>
        Logout
      </button>
    </aside>
  );
}

export default Sidebar;