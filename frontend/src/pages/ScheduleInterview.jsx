import { useEffect, useState } from "react";
import Sidebar from "../components/Sidebar";
import api from "../services/api";
import "../styles/candidates.css";
import "../styles/schedule.css";

function ScheduleInterview() {
  const [candidates, setCandidates] = useState([]);
  const [result, setResult] = useState(null);
  const [errorMessage, setErrorMessage] = useState("");

  const [formData, setFormData] = useState({
    candidateId: "",
    requiredSkill: "",
    interviewDate: "",
    startTime: "",
    endTime: "",
    interviewRound: "",
  });

  useEffect(() => {
    const loadCandidates = async () => {
      try {
        const response = await api.get("/candidates");
        setCandidates(response.data);
      } catch (error) {
        console.error("Failed to load candidates", error);
      }
    };

    loadCandidates();
  }, []);

  const handleChange = (e) => {
    const { name, value } = e.target;

    setErrorMessage("");

    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));

    if (name === "candidateId") {
      const selectedCandidate = candidates.find(
        (candidate) => candidate.userId === Number(value)
      );

      if (selectedCandidate) {
        setFormData((prev) => ({
          ...prev,
          candidateId: value,
          requiredSkill: selectedCandidate.primarySkill,
        }));
      }
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    setResult(null);
    setErrorMessage("");

    // Frontend validation
    if (formData.endTime <= formData.startTime) {
      setErrorMessage("End time must be after start time.");
      return;
    }

    try {
      const response = await api.post("/interviews", {
        candidateId: Number(formData.candidateId),
        requiredSkill: formData.requiredSkill,
        interviewDate: formData.interviewDate,
        startTime: `${formData.startTime}:00`,
        endTime: `${formData.endTime}:00`,
        interviewRound: formData.interviewRound,
      });

      setResult(response.data);

      setErrorMessage("");
    } catch (error) {
      console.error("Failed to schedule interview", error);

      const backendMessage =
        error.response?.data?.message ||
        error.response?.data?.error ||
        "Unable to schedule interview. Please check the details and try again.";

      setErrorMessage(backendMessage);
    }
  };

  return (
    <div className="page-layout">
      <Sidebar />

      <main className="page-content">
        <div className="page-header">
          <div>
            <h1>Schedule Interview</h1>
            <p>
              Create an interview and automatically assign the best interviewer.
            </p>
          </div>
        </div>

        <div className="schedule-grid">
          <form className="schedule-form" onSubmit={handleSubmit}>
            <h2>Interview Details</h2>

            <label>Candidate</label>

            <select
              name="candidateId"
              value={formData.candidateId}
              onChange={handleChange}
              required
            >
              <option value="">Select candidate</option>

              {candidates.map((candidate) => (
                <option
                  key={candidate.userId}
                  value={candidate.userId}
                >
                  {candidate.name} — {candidate.primarySkill}
                </option>
              ))}
            </select>

            <label>Required Skill</label>

            <input
              name="requiredSkill"
              value={formData.requiredSkill}
              onChange={handleChange}
              placeholder="Java"
              required
            />

            <label>Interview Round</label>

            <input
              name="interviewRound"
              value={formData.interviewRound}
              onChange={handleChange}
              placeholder="Technical Round 1"
              required
            />

            <label>Date</label>

            <input
              type="date"
              name="interviewDate"
              value={formData.interviewDate}
              onChange={handleChange}
              required
            />

            <div className="time-grid">
              <div>
                <label>Start Time</label>

                <input
                  type="time"
                  name="startTime"
                  value={formData.startTime}
                  onChange={handleChange}
                  required
                />
              </div>

              <div>
                <label>End Time</label>

                <input
                  type="time"
                  name="endTime"
                  value={formData.endTime}
                  onChange={handleChange}
                  required
                />
              </div>
            </div>

            {errorMessage && (
              <div className="schedule-error">
                <strong>Unable to schedule interview</strong>
                <span>{errorMessage}</span>
              </div>
            )}

            <button
              className="primary-button schedule-button"
              type="submit"
            >
              Auto Assign & Schedule
            </button>
          </form>

          <div className="assignment-panel">
            <span className="section-label">
              AUTO ASSIGNMENT
            </span>

            <h2>Assignment Summary</h2>

            {!result ? (
              <div className="assignment-empty">
                Schedule an interview to see the automatic assignment decision.
              </div>
            ) : (
              <div className="assignment-result">
                <div className="result-row">
                  <span>Candidate</span>
                  <strong>{result.candidateName}</strong>
                </div>

                <div className="result-row">
                  <span>Required Skill</span>
                  <strong>{result.requiredSkill}</strong>
                </div>

                <div className="result-row selected-row">
                  <span>Assigned Interviewer</span>
                  <strong>{result.interviewerName}</strong>
                </div>

                <div className="result-row">
                  <span>Employee ID</span>
                  <strong>{result.interviewerEmployeeId}</strong>
                </div>

                <div className="result-row">
                  <span>Previous Load</span>
                  <strong>{result.previousLoad}</strong>
                </div>

                <div className="result-row">
                  <span>New Load</span>
                  <strong>{result.newLoad}</strong>
                </div>

                <div className="reason-box">
                  <span>Why this interviewer?</span>

                  <p>{result.assignmentReason}</p>
                </div>
              </div>
            )}
          </div>
        </div>
      </main>
    </div>
  );
}

export default ScheduleInterview;