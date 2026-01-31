package com.springbootrest.repo;
import java.util.ArrayList;
import java.util.List;
import com.springbootrest.model.Jobpost;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
@Component
public class Jobrepo {
    List<Jobpost> jobs=new ArrayList<>();
    public Jobrepo(){
        jobs.add(new Jobpost(1L,"Java Developer","Java Developer with Spring Boot experience","Bangalore"));
        jobs.add(new Jobpost(2L,"Frontend Developer","Frontend Developer with React experience","Hyderabad"));
        jobs.add(new Jobpost(3L,"Fullstack Developer","Fullstack Developer with MEAN stack experience","Pune"));
    }
    public List<Jobpost> getalljobposts(){
        System.out.println("Inside repo");
        return jobs;
    }
    public Jobpost getjob(long postId) {
        for(Jobpost j:jobs){
        if(j.getId()==postId)
         {
            return j;

        }     
    }   
        return null;
        
         }
    public void addjob(Jobpost jobpost) {
        jobs.add(jobpost);
    }
    public void updatejob(Jobpost jobpost) {
        for(Jobpost j:jobs)

        {
            if(j.getId()==jobpost.getId())
            {
                j.setId(jobpost.getId());
                j.setTitle(jobpost.getTitle());
                j.setJd(jobpost.getJd());
                j.setLocation(jobpost.getLocation());
            }
    

       }
       
    }
    public void deletejob(int postid) {

for(Jobpost j:jobs)
{
    if(j.getId()==postid)
    {
        jobs.remove(j);
        break;
    }
}  
; }
    }



