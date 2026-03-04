package com.findjobs.FindJobs.job.impl;

import com.findjobs.FindJobs.Job;
import com.findjobs.FindJobs.job.JobCreateDTO;
import com.findjobs.FindJobs.job.JobService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class JobServiceImpl implements JobService {

    private List<Job> jobs = new ArrayList<>();
    private  int id;

    JobServiceImpl(){
        id = 1;
    }
    @Override
    public List<Job> findall() {
        return jobs;
    }

    @Override
    public void createJob(JobCreateDTO jobDto) {
        Job job = new Job(id,jobDto.getTitle(), jobDto.getDescription(), jobDto.getMinSalary(),jobDto.getMaxSalary(), jobDto.getLocation() );
        jobs.add(job);
        id++;


    }

    public Optional<Job> findById(int id){
        for (Job job: jobs){
            if(job.getId() == id){
                return Optional.of(job);
            }
        }
        return Optional.empty();

    }
}
