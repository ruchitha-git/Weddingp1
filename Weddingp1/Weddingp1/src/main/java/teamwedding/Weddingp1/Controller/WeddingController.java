package teamwedding.Weddingp1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamwedding.Weddingp1.Entity.Wedding;
import teamwedding.Weddingp1.Service.WeddingService;

import java.util.List;

@RestController
@RequestMapping("/Wedding")
public class WeddingController {
    @Autowired
    WeddingService weddingService;
    @CrossOrigin(origins = "http://localhost:3000")
    @PostMapping("/insert/{themeId}/{userId}")
    public Wedding insertdata(@RequestBody Wedding wedding,
                              @PathVariable Integer themeId,
                              @PathVariable Long userId) {

        return weddingService.insertdata(wedding, themeId, userId);
    }
    @GetMapping("/count")
    public long getUserCount() {
        return weddingService.getUserCount();
    }
    @GetMapping("/fetch")
    public List<Wedding> getweddingdetails()
    {
        return weddingService.getweddingdetails();
    }
    @GetMapping("/fetch/{wid}")
    public Wedding getweddingdetailsbyid(@PathVariable Long wid) {
        return weddingService.getweddingdetailsbyid(wid);
    }

    @PutMapping("/update/{wid}")
    public Wedding updatedata(@PathVariable Long wid,@RequestBody Wedding wedding)
    {
        return weddingService.updatedata(wid,wedding);
    }
    @DeleteMapping("/delete/{wid}")
    public String deletedata(@PathVariable Long wid)
    {
        return weddingService.deletedata(wid);
    }
}


