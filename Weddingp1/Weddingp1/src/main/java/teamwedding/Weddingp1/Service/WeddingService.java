package teamwedding.Weddingp1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import teamwedding.Weddingp1.Entity.Themes;
import teamwedding.Weddingp1.Entity.Users11;
import teamwedding.Weddingp1.Entity.Wedding;
import teamwedding.Weddingp1.Repositotary.ThemesRepo;
import teamwedding.Weddingp1.Repositotary.Users11Repo;
import teamwedding.Weddingp1.Repositotary.WeddingRepo;

import java.util.List;

@Service
public class WeddingService {
    @Autowired
    WeddingRepo weddingRepo;
    @Autowired
    ThemesRepo themesRepo;
    @Autowired
    Users11Repo usersRepo;
    public Wedding insertdata(Wedding wedding, Integer themeId, Long userId) {

        Themes theme = themesRepo.findById(themeId)
                .orElseThrow(() -> new RuntimeException("Theme not found"));

        Users11 user = usersRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        wedding.setThemes(theme);
        wedding.setUsers(user);

        return weddingRepo.save(wedding);
    }
    public long getUserCount() {
        return weddingRepo.count();
    }

    public List<Wedding> getweddingdetails(){
        return weddingRepo.findAll();
    }

    public Wedding getweddingdetailsbyid(Long wid)
    {
        return weddingRepo.findById(wid).orElse(null);
    }

    public Wedding getweddingById(Long wid)
    {
        return weddingRepo.findById(wid).orElse(null);
    }



    public Wedding updatedata(Long wid, Wedding wedding1)
    {
        Wedding r=weddingRepo.findById(wid).orElse(null);
        r.setBride_name(wedding1.getBride_name());
        r.setGroom_name(wedding1.getGroom_name());
        r.setWedding_date(wedding1.getWedding_date());
        r.setLocation(wedding1.getLocation());
        r.setTotal_budget(wedding1.getTotal_budget());
        return weddingRepo.save(r);
    }

    public String deletedata(Long wid){
        weddingRepo.deleteById(wid);
        return "deleted data successfully";
    }
}



