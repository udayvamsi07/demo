package com.springbootrest.service;
import com.springbootrest.model.Jobpost;
import com.springbootrest.repo.Jobrepo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
@Service
@Component
public class JobService {
    @Autowired
    private Jobrepo obj;

public List<Jobpost> getalljobposts()
{
    System.out.println("Inside service");
    return obj.getalljobposts();
}

public Jobpost getpost(long postId) {
    return obj.getjob(postId);
    }

public void addjobpost(Jobpost jobpost) {
    obj.addjob(jobpost);
}

public void updatejob(Jobpost jobpost) {
     obj.updatejob(jobpost);
     
     
    }

public void deletejob(int postid) {
 obj.deletejob(postid);}

}
