package com.nanda.interviewportal.dto;

public class ScheduleInterviewResponse {

    private Long interviewId;
    private String candidateName;
    private String requiredSkill;
    private String interviewerName;
    private String interviewerEmployeeId;
    private Integer previousLoad;
    private Integer newLoad;
    private String assignmentReason;

    public ScheduleInterviewResponse() {
    }

    public ScheduleInterviewResponse(
            Long interviewId,
            String candidateName,
            String requiredSkill,
            String interviewerName,
            String interviewerEmployeeId,
            Integer previousLoad,
            Integer newLoad,
            String assignmentReason
    ) {
        this.interviewId = interviewId;
        this.candidateName = candidateName;
        this.requiredSkill = requiredSkill;
        this.interviewerName = interviewerName;
        this.interviewerEmployeeId = interviewerEmployeeId;
        this.previousLoad = previousLoad;
        this.newLoad = newLoad;
        this.assignmentReason = assignmentReason;
    }

    public Long getInterviewId() {
        return interviewId;
    }

    public void setInterviewId(Long interviewId) {
        this.interviewId = interviewId;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }

    public String getRequiredSkill() {
        return requiredSkill;
    }

    public void setRequiredSkill(String requiredSkill) {
        this.requiredSkill = requiredSkill;
    }

    public String getInterviewerName() {
        return interviewerName;
    }

    public void setInterviewerName(String interviewerName) {
        this.interviewerName = interviewerName;
    }

    public String getInterviewerEmployeeId() {
        return interviewerEmployeeId;
    }

    public void setInterviewerEmployeeId(String interviewerEmployeeId) {
        this.interviewerEmployeeId = interviewerEmployeeId;
    }

    public Integer getPreviousLoad() {
        return previousLoad;
    }

    public void setPreviousLoad(Integer previousLoad) {
        this.previousLoad = previousLoad;
    }

    public Integer getNewLoad() {
        return newLoad;
    }

    public void setNewLoad(Integer newLoad) {
        this.newLoad = newLoad;
    }

    public String getAssignmentReason() {
        return assignmentReason;
    }

    public void setAssignmentReason(String assignmentReason) {
        this.assignmentReason = assignmentReason;
    }
}