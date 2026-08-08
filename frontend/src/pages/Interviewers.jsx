import { useEffect, useState } from "react";
import Sidebar from "../components/Sidebar";
import api from "../services/api";
import "../styles/candidates.css";
import "../styles/interviewers.css";

function Interviewers() {
  const [interviewers, setInterviewers] = useState([]);
  const [showForm, setShowForm] = useState(false);

  const [formData, setFormData] = useState({
    name: "",
    email: "",
    employeeId: "",
    department: "",
    salary: "",
    primarySkill: "",
    maxLoad: 5,
  });

  const loadInterviewers = async () => {
    try {
      const response = await api.get("/interviewers");
      setInterviewers(response.data);
    } catch (error) {
      console.error("Failed to load interviewers", error);
    }
  };

  useEffect(() => {
    loadInterviewers();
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
      await api.post("/interviewers", {
        ...formData,
        salary: Number(formData.salary),
        maxLoad: Number(formData.maxLoad),
      });

      setFormData({
        name: "",
        email: "",
        employeeId: "",
        department: "",
        salary: "",
        primarySkill: "",
        maxLoad: 5,
      });

      setShowForm(false);
      loadInterviewers();
    } catch (error) {
      console.error("Failed to add interviewer", error);
    }
  };

  return (
    <div className="page-layout">
      <Sidebar />

      <main className="page-content">
        <div className="page-header">
          <div>
            <h1>Interviewers</h1>
            <p>Manage interviewer profiles, skills and workload.</p>
          </div>

          <button
            className="primary-button"
            onClick={() => setShowForm(!showForm)}
          >
            {showForm ? "Close" : "+ Add Interviewer"}
          </button>
        </div>

        {showForm && (
          <form className="interviewer-form" onSubmit={handleSubmit}>
            <div className="form-grid">
              <input
                name="name"
                placeholder="Name"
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
                name="employeeId"
                placeholder="Employee ID"
                value={formData.employeeId}
                onChange={handleChange}
                required
              />

              <input
                name="department"
                placeholder="Department"
                value={formData.department}
                onChange={handleChange}
                required
              />

              <input
                name="salary"
                type="number"
                placeholder="Salary"
                value={formData.salary}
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

              <input
                name="maxLoad"
                type="number"
                min="1"
                placeholder="Maximum interview load"
                value={formData.maxLoad}
                onChange={handleChange}
                required
              />
            </div>

            <button className="primary-button" type="submit">
              Save Interviewer
            </button>
          </form>
        )}

        <div className="table-card">
          <table>
            <thead>
              <tr>
                <th>Name</th>
                <th>Employee ID</th>
                <th>Skill</th>
                <th>Department</th>
                <th>Current Load</th>
                <th>Max Load</th>
                <th>Availability</th>
              </tr>
            </thead>

            <tbody>
              {interviewers.length === 0 ? (
                <tr>
                  <td colSpan="7" className="empty-state">
                    No interviewers found.
                  </td>
                </tr>
              ) : (
                interviewers.map((interviewer) => (
                  <tr key={interviewer.userId}>
                    <td>{interviewer.name}</td>
                    <td>{interviewer.employeeId}</td>
                    <td>{interviewer.primarySkill}</td>
                    <td>{interviewer.department}</td>
                    <td>{interviewer.interviewLoad}</td>
                    <td>{interviewer.maxLoad}</td>
                    <td>
                      <span
                        className={
                          interviewer.available
                            ? "availability available"
                            : "availability unavailable"
                        }
                      >
                        {interviewer.available ? "Available" : "Unavailable"}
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

export default Interviewers;