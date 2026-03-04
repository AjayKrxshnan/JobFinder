package com.findjobs.FindJobs.job;

import com.findjobs.FindJobs.Job;

import java.util.List;
import java.util.Optional;

public interface JobService {

    List<Job> findall();
    void createJob(JobCreateDTO job);
    Optional<Job> findById(int id);
}
