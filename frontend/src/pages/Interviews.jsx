import { useEffect, useState } from "react";
import Sidebar from "../components/Sidebar";
import api from "../services/api";
import "../styles/candidates.css";
import "../styles/interviews.css";

function Interviews() {
  const [interviews, setInterviews] = useState([]);
  const [loading, setLoading] = useState(true);

  const loadInterviews = async () => {
    try {
      const response = await api.get("/interviews");
      setInterviews(response.data);
    } catch (error) {
      console.error("Failed to load interviews", error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadInterviews();
  }, []);

  const formatTime = (time) => {
    if (!time) return "-";
    return time.substring(0, 5);
  };

  return (
    <div className="page-layout">
      <Sidebar />

      <main className="page-content">
        <div className="page-header">
          <div>
            <h1>Interviews</h1>
            <p>
              View scheduled interviews and interviewer assignments.
            </p>
          </div>

          <div className="interview-count">
            {interviews.length} Interviews
          </div>
        </div>

        <div className="table-card">
          <table>
            <thead>
              <tr>
                <th>Candidate</th>
                <th>Interviewer</th>
                <th>Skill</th>
                <th>Round</th>
                <th>Date</th>
                <th>Time</th>
                <th>Status</th>
              </tr>
            </thead>

            <tbody>
              {loading ? (
                <tr>
                  <td colSpan="7" className="empty-state">
                    Loading interviews...
                  </td>
                </tr>
              ) : interviews.length === 0 ? (
                <tr>
                  <td colSpan="7" className="empty-state">
                    No interviews scheduled.
                  </td>
                </tr>
              ) : (
                interviews.map((interview) => (
                  <tr key={interview.interviewId}>
                    <td>
                      <div className="candidate-cell">
                        <strong>{interview.candidate?.name}</strong>
                        <span>{interview.candidate?.email}</span>
                      </div>
                    </td>

                    <td>
                      <div className="candidate-cell">
                        <strong>{interview.interviewer?.name}</strong>
                        <span>
                          {interview.interviewer?.employeeId}
                        </span>
                      </div>
                    </td>

                    <td>{interview.requiredSkill}</td>

                    <td>{interview.interviewRound}</td>

                    <td>{interview.interviewDate}</td>

                    <td>
                      {formatTime(interview.startTime)}
                      {" - "}
                      {formatTime(interview.endTime)}
                    </td>

                    <td>
                      <span
                        className={`status-badge ${interview.status?.toLowerCase()}`}
                      >
                        {interview.status}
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

export default Interviews;