package teamwedding.Weddingp1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import teamwedding.Weddingp1.Entity.Feedback;
import teamwedding.Weddingp1.Entity.Guests;
import teamwedding.Weddingp1.Repositotary.FeedbackRepo;
import teamwedding.Weddingp1.Repositotary.GuestRepo;

import java.util.List;

@Service
public class FeedbackServ {
    @Autowired
    FeedbackRepo feedbackRepo;
    @Autowired
    GuestRepo guestRepo;

    public Feedback insertdata(Long gid, Feedback feedback) {
        Guests guests=guestRepo.findById(gid).orElse(null);
        return feedbackRepo.save(feedback);
    }

    public List<Feedback> fetchdata() {
        return feedbackRepo.findAll();
    }

    public Feedback fetchdatabyid(Long fid, Feedback feedback) {
        return feedbackRepo.findById(fid).orElse(null);
    }

    public Feedback updatedata(Long fid, Feedback feedback) {
        Feedback f=feedbackRepo.findById(fid).orElse(null);
        f.setGuests(feedback.getGuests());
        f.setComments(feedback.getComments());
        f.setGuests(feedback.getGuests());
        f.setSentiment_results(feedback.getSentiment_results());
        return feedbackRepo.save(f);

    }

    public String deletedata(Long fid, Feedback feedback) {
        feedbackRepo.deleteById(fid);
        return "data deleted successfully";
    }
}
