package com.luna.SpringbootRest.controller;

import com.luna.SpringbootRest.model.JobPost;
import com.luna.SpringbootRest.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class JobController {
    @Autowired
    private JobService jobService;

    @GetMapping("posts")
    public List<JobPost> findAllJobs(){
        return jobService.findAllJobs();
    }

    @GetMapping(path = "post/{postId}", produces = {"application/json"})
    public JobPost findJob(@PathVariable int postId){
        System.out.println("Postid : " + postId );
        return jobService.findJob(postId);
    }

    @PostMapping(path = "post", consumes = { "application/json" })
    public List<JobPost> addJob(@RequestBody JobPost post){
        System.out.println("Received _ " + post);
        jobService.addJob(post);
        return jobService.findAllJobs();
    }

    @PutMapping("post")
    public JobPost updateJob(@RequestBody JobPost jobPost){
        jobService.updateJob(jobPost);
        return jobService.findJob(jobPost.getPostId());
    }

    @DeleteMapping("post/{postId}")
    public String deleteJob(@PathVariable int postId){
        jobService.deleteJob(postId);
        return "Job deleted successfully!";
    }

    @GetMapping("load")
    public String loadData() {
        jobService.load();
        return "Data loaded successfully";
    }

    @GetMapping("posts/search/{keyword}")
    public List<JobPost> searchByKeyword(@PathVariable("keyword") String keyword) {
        System.out.println("in search");
        return jobService.search(keyword);
    }
}
