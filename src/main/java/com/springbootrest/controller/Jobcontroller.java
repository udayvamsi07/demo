package com.springbootrest.controller;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import com.springbootrest.service.JobService;
import com.springbootrest.model.Jobpost;
import java.util.List;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class Jobcontroller {
    @Autowired
    private JobService js;


    @GetMapping("/jobPosts")
    public List<Jobpost> getalljobposts()
    {
        System.out.println("Inside controller");

    return js.getalljobposts(); 
    }

    
    
    @GetMapping("jobPost/{postId}")
     public Jobpost singleJobpost(@PathVariable("postId")int postId)
    {
        return js.getpost( postId);
    }
    


@PostMapping("/jobPost")
public void addjobpost(@RequestBody Jobpost jobpost)
{
    js.addjobpost(jobpost);
}

@PutMapping("jobPost")
public Jobpost updatejob(@RequestBody Jobpost jobpost)
{
    js.updatejob(jobpost);
    return js.getpost(jobpost.getId());
}


@DeleteMapping("jobPost/{PostId}")
public String deletejob(@PathVariable("PostId") int postid)
{
     js.deletejob(postid);
    return"deleted successfully";
}



}
