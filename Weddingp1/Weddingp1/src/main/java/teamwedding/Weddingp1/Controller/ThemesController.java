package teamwedding.Weddingp1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamwedding.Weddingp1.Entity.Themes;
import teamwedding.Weddingp1.Service.ThemesService;

import java.util.List;

@RestController
@RequestMapping("/themes")
public class ThemesController {
    @Autowired
    private ThemesService themesService;
    @CrossOrigin(origins = "http://localhost:3000")

    @PostMapping("/insert")
    public Themes insert(@RequestBody Themes themes) {
        return themesService.insert(themes);
    }

    @GetMapping("/fetch")
    public List<Themes> get() {
        return themesService.get();
    }

    @GetMapping("/fetch/{id}")
    public Themes getbyid(@PathVariable("id") Integer themeid) {
        return themesService.getbythemeid(themeid);
    }

    @PutMapping("/update/{id}")
    public Themes update(@PathVariable("id") Integer themeid,
                         @RequestBody Themes themes) {
        return themesService.update(themeid, themes);
    }

    @DeleteMapping("/delete/{id}")
    public String del(@PathVariable("id") Integer themeid) {
        return themesService.delete(themeid);
    }
}
