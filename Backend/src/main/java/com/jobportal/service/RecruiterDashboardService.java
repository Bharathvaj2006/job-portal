
package com.jobportal.service;

import com.jobportal.dto.*;
import com.jobportal.entity.*;
import com.jobportal.repository.JobRepository;
import com.jobportal.repository.JobApplicationRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class RecruiterDashboardService {

    private final JobRepository jobRepository;
    private final JobApplicationRepository jobApplicationRepository;
    private final JobService jobService;
    private final JobApplicationService jobApplicationService;

    public RecruiterDashboardService(
            JobRepository jobRepository,
            JobApplicationRepository jobApplicationRepository,
            JobService jobService,
            JobApplicationService jobApplicationService) {

        this.jobRepository = jobRepository;
        this.jobApplicationRepository = jobApplicationRepository;
        this.jobService = jobService;
        this.jobApplicationService = jobApplicationService;
    }

    public RecruiterDashboardResponse getDashboard(User recruiter) {

        Long recruiterId = recruiter.getId();

        long totalJobs =
                jobRepository.countByRecruiter_Id(recruiterId);

        long activeJobs =
                jobRepository.countByRecruiter_IdAndStatus(
                        recruiterId,
                        JobStatus.ACTIVE
                );

        long totalApplications =
                jobApplicationRepository.countByJob_Recruiter_Id(
                        recruiterId
                );

        long pendingApplications =
                jobApplicationRepository
                        .countByJob_Recruiter_IdAndStatus(
                                recruiterId,
                                ApplicationStatus.APPLIED
                        );

        PageResponse<JobResponse> recentJobsPage =
                jobService.getRecruiterJobs(
                        recruiter,
                        PageRequest.of(
                                0,
                                5,
                                Sort.by(Sort.Direction.DESC, "createdAt")
                        )
                );

        PageResponse<JobApplicationResponse> recentApplicationsPage =
                jobApplicationService.getRecruiterApplications(
                        recruiter,
                        PageRequest.of(
                                0,
                                5,
                                Sort.by(Sort.Direction.DESC, "appliedAt")
                        )
                );

        RecruiterDashboardResponse response =
                new RecruiterDashboardResponse();

        response.setTotalJobs(totalJobs);
        response.setActiveJobs(activeJobs);
        response.setTotalApplications(totalApplications);
        response.setPendingApplications(pendingApplications);

        response.setRecentJobs(recentJobsPage.getContent());
        response.setRecentApplications(
                recentApplicationsPage.getContent()
        );

        return response;
    }
}
