package teamwedding.Weddingp1.Controller;

import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamwedding.Weddingp1.Entity.Feedback;
import teamwedding.Weddingp1.Service.FeedbackServ;

import java.util.List;

@RestController
@RequestMapping("/Feedback")
public class FeedbackCon {
    @Autowired
    FeedbackServ feedbackServ;
    @CrossOrigin(origins = "http://localhost:3000")
    @PostMapping("/insert/{gid}")
    public Feedback insertdata(@PathVariable Long gid, @RequestBody Feedback feedback)
    {
        return feedbackServ.insertdata(gid,feedback);
    }
    @GetMapping("/fetch")
    public List<Feedback> fetchdata()
    {
        return feedbackServ.fetchdata();
    }
    @GetMapping("/fetch/{fid}")
    public Feedback fetchdatabyid(@PathVariable Long fid,@RequestBody Feedback feedback)
    {
        return feedbackServ.fetchdatabyid(fid,feedback);
    }
    @PutMapping("/update/{fid}")
    public Feedback updatedata(@PathVariable Long fid,@RequestBody Feedback feedback)
    {
        return feedbackServ.updatedata(fid,feedback);
    }
    @DeleteMapping("/delete/{fid}")
    public String deletedata(@PathVariable Long fid,@RequestBody Feedback feedback)
    {
        return feedbackServ.deletedata(fid,feedback);
    }
}
