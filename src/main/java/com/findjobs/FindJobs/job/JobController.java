package com.findjobs.FindJobs.job;

import com.findjobs.FindJobs.Job;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/job")
public class JobController {

    //@Autowired
    //private JobService jobService;

    private JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/")
    List<Job> viewJobs(){
        return jobService.findall();
    }

    @PostMapping("/")
    public String createJob(@RequestBody JobCreateDTO job){
        jobService.createJob(job);
        return "job added successfully";
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findJobById(@PathVariable int id){
        Optional<Job> job = jobService.findById(id);
        if(job.isPresent()){
            return ResponseEntity.ok(job.get());
        }
        else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Job not found");
        }

    }

}
