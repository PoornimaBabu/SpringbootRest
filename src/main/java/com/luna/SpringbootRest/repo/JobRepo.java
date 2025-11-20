package com.luna.SpringbootRest.repo;

import com.luna.SpringbootRest.model.JobPost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface JobRepo extends JpaRepository<JobPost, Integer> {

    List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);
}

//    public List<JobPost> findAllJobs(){
//        return jobs;
//    }
//
//    public void addJob(JobPost job){
//        jobs.add(job);
//    }
//
//    public JobPost findJob(int postId) {
//        for(JobPost job : jobs) {
//            if(job.getPostId() == postId) return job;
//        }
//        return null;
//    }
//
//    public void updateJob(JobPost post) {
//        for (JobPost job : jobs){
//            if(job.getPostId() == post.getPostId()){
//                job.setPostProfile(post.getPostProfile());
//                job.setPostDesc(post.getPostDesc());
//                job.setReqExperience(post.getReqExperience());
//                job.setPostTechStack(post.getPostTechStack());
//            }
//        }
//    }
//
//    public void deleteJob(int postId) {
//        for (JobPost job : jobs) {
//            if (job.getPostId() == postId) {
//                jobs.remove(job);
//            }
//        }
//    }
