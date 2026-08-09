package teamwedding.Weddingp1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import teamwedding.Weddingp1.Entity.Themes;
import teamwedding.Weddingp1.Repositotary.ThemesRepo;

import java.util.List;
@Service
public class ThemesService {

    @Autowired
    private ThemesRepo themesRepo;

    public Themes insert(Themes themes) {
        return themesRepo.save(themes);
    }

    public List<Themes> get() {
        return themesRepo.findAll();
    }

    public Themes getbythemeid(Integer themeid) {
        return themesRepo.findById(themeid).orElse(null);
    }

    public Themes update(Integer themeid, Themes themes) {

        Themes t = themesRepo.findById(themeid).orElse(null);

        if (t == null) {
            return null;
        }

        t.setThemename(themes.getThemename());
        t.setThemecategory(themes.getThemecategory());
        t.setEstimation_cost(themes.getEstimation_cost());

        return themesRepo.save(t);
    }

    public String delete(Integer themeid) {
        themesRepo.deleteById(themeid);
        return "Successfully Deleted";
    }
}