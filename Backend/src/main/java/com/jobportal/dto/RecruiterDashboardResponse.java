
package com.jobportal.dto;

import java.util.List;

public class RecruiterDashboardResponse {

    private long totalJobs;
    private long activeJobs;
    private long totalApplications;
    private long pendingApplications;

    private List<JobResponse> recentJobs;
    private List<JobApplicationResponse> recentApplications;

    public RecruiterDashboardResponse() {
    }

    public long getTotalJobs() {
        return totalJobs;
    }

    public void setTotalJobs(long totalJobs) {
        this.totalJobs = totalJobs;
    }

    public long getActiveJobs() {
        return activeJobs;
    }

    public void setActiveJobs(long activeJobs) {
        this.activeJobs = activeJobs;
    }

    public long getTotalApplications() {
        return totalApplications;
    }

    public void setTotalApplications(long totalApplications) {
        this.totalApplications = totalApplications;
    }

    public long getPendingApplications() {
        return pendingApplications;
    }

    public void setPendingApplications(long pendingApplications) {
        this.pendingApplications = pendingApplications;
    }

    public List<JobResponse> getRecentJobs() {
        return recentJobs;
    }

    public void setRecentJobs(List<JobResponse> recentJobs) {
        this.recentJobs = recentJobs;
    }

    public List<JobApplicationResponse> getRecentApplications() {
        return recentApplications;
    }

    public void setRecentApplications(
            List<JobApplicationResponse> recentApplications) {
        this.recentApplications = recentApplications;
    }
}
