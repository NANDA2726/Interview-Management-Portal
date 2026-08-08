import { useEffect, useState } from "react";
import Sidebar from "../components/Sidebar";
import api from "../services/api";
import "../styles/candidates.css";

function Candidates() {
  const [candidates, setCandidates] = useState([]);
  const [showForm, setShowForm] = useState(false);

  const [formData, setFormData] = useState({
    name: "",
    email: "",
    phone: "",
    experience: "",
    primarySkill: "",
    status: "APPLIED",
  });

  const loadCandidates = async () => {
    try {
      const response = await api.get("/candidates");
      setCandidates(response.data);
    } catch (error) {
      console.error("Failed to load candidates", error);
    }
  };

  useEffect(() => {
    loadCandidates();
  }, []);

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await api.post("/candidates", {
        ...formData,
        experience: Number(formData.experience),
      });

      setFormData({
        name: "",
        email: "",
        phone: "",
        experience: "",
        primarySkill: "",
        status: "APPLIED",
      });

      setShowForm(false);
      loadCandidates();
    } catch (error) {
      console.error("Failed to add candidate", error);
    }
  };

  return (
    <div className="page-layout">
      <Sidebar />

      <main className="page-content">
        <div className="page-header">
          <div>
            <h1>Candidates</h1>
            <p>Manage candidates participating in the interview process.</p>
          </div>

          <button
            className="primary-button"
            onClick={() => setShowForm(!showForm)}
          >
            {showForm ? "Close" : "+ Add Candidate"}
          </button>
        </div>

        {showForm && (
          <form className="candidate-form" onSubmit={handleSubmit}>
            <div className="form-grid">
              <input
                name="name"
                placeholder="Candidate name"
                value={formData.name}
                onChange={handleChange}
                required
              />

              <input
                name="email"
                type="email"
                placeholder="Email"
                value={formData.email}
                onChange={handleChange}
                required
              />

              <input
                name="phone"
                placeholder="Phone"
                value={formData.phone}
                onChange={handleChange}
                required
              />

              <input
                name="experience"
                type="number"
                min="0"
                placeholder="Experience (years)"
                value={formData.experience}
                onChange={handleChange}
                required
              />

              <input
                name="primarySkill"
                placeholder="Primary skill"
                value={formData.primarySkill}
                onChange={handleChange}
                required
              />

              <select
                name="status"
                value={formData.status}
                onChange={handleChange}
              >
                <option value="APPLIED">Applied</option>
                <option value="SCHEDULED">Scheduled</option>
                <option value="INTERVIEWED">Interviewed</option>
                <option value="SELECTED">Selected</option>
                <option value="REJECTED">Rejected</option>
              </select>
            </div>

            <button className="primary-button" type="submit">
              Save Candidate
            </button>
          </form>
        )}

        <div className="table-card">
          <table>
            <thead>
              <tr>
                <th>Name</th>
                <th>Email</th>
                <th>Skill</th>
                <th>Experience</th>
                <th>Status</th>
              </tr>
            </thead>

            <tbody>
              {candidates.length === 0 ? (
                <tr>
                  <td colSpan="5" className="empty-state">
                    No candidates found.
                  </td>
                </tr>
              ) : (
                candidates.map((candidate) => (
                  <tr key={candidate.userId}>
                    <td>{candidate.name}</td>
                    <td>{candidate.email}</td>
                    <td>{candidate.primarySkill}</td>
                    <td>{candidate.experience} yrs</td>
                    <td>
                      <span
                        className={`status-badge ${candidate.status?.toLowerCase()}`}
                      >
                        {candidate.status}
                      </span>
                    </td>
                  </tr>
                ))
              )}
            </tbody>
          </table>
        </div>
      </main>
    </div>
  );
}

export default Candidates;