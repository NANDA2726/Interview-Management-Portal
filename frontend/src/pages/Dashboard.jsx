import { useEffect, useState } from "react";
import Sidebar from "../components/Sidebar";
import api from "../services/api";
import "../styles/dashboard.css";

function Dashboard() {
  const [candidateCount, setCandidateCount] = useState(0);
  const [interviewerCount, setInterviewerCount] = useState(0);
  const [interviews, setInterviews] = useState([]);

  useEffect(() => {
    const loadDashboardData = async () => {
      try {
        const [candidateRes, interviewerRes, interviewRes] =
          await Promise.all([
            api.get("/candidates"),
            api.get("/interviewers"),
            api.get("/interviews"),
          ]);

        setCandidateCount(candidateRes.data.length);
        setInterviewerCount(interviewerRes.data.length);
        setInterviews(interviewRes.data);
      } catch (error) {
        console.error("Failed to load dashboard data", error);
      }
    };

    loadDashboardData();
  }, []);

  const formatTime = (time) => {
    if (!time) return "-";
    return time.substring(0, 5);
  };

  return (
    <div className="dashboard-layout">
      <Sidebar />

      <main className="dashboard-content">
        <div className="dashboard-header">
          <div>
            <h1>Dashboard</h1>
            <p>
              Overview of candidates, interviewers and scheduled interviews.
            </p>
          </div>

          <div className="user-badge">
            {localStorage.getItem("email")}
          </div>
        </div>

        <div className="stats-grid">
          <div className="stat-card">
            <span>Total Candidates</span>
            <h2>{candidateCount}</h2>
          </div>

          <div className="stat-card">
            <span>Interviewers</span>
            <h2>{interviewerCount}</h2>
          </div>

          <div className="stat-card">
            <span>Scheduled Interviews</span>
            <h2>{interviews.length}</h2>
          </div>

          <div className="stat-card highlight-card">
            <span>Assignment Strategy</span>
            <h3>Load Balanced</h3>
            <p>Skill + availability + current load</p>
          </div>
        </div>

        <section className="dashboard-section">
          <div className="section-header">
            <div>
              <span className="section-label">RECENT ACTIVITY</span>
              <h2>Upcoming Interviews</h2>
              <p>
                Latest scheduled interviews and interviewer assignments.
              </p>
            </div>
          </div>

          {interviews.length === 0 ? (
            <div className="dashboard-empty">
              No interviews scheduled yet.
            </div>
          ) : (
            <div className="activity-list">
              {interviews.slice(-5).reverse().map((interview) => (
                <div
                  className="activity-item"
                  key={interview.interviewId}
                >
                  <div className="activity-person">
                    <strong>
                      {interview.candidate?.name}
                    </strong>

                    <span>
                      {interview.interviewRound}
                    </span>
                  </div>

                  <div className="activity-person">
                    <strong>
                      {interview.interviewer?.name}
                    </strong>

                    <span>
                      {interview.requiredSkill}
                    </span>
                  </div>

                  <div className="activity-date">
                    <strong>
                      {interview.interviewDate}
                    </strong>

                    <span>
                      {formatTime(interview.startTime)}
                      {" - "}
                      {formatTime(interview.endTime)}
                    </span>
                  </div>

                  <span
                    className={`activity-status ${
                      interview.status?.toLowerCase()
                    }`}
                  >
                    {interview.status}
                  </span>
                </div>
              ))}
            </div>
          )}
        </section>
      </main>
    </div>
  );
}

export default Dashboard;