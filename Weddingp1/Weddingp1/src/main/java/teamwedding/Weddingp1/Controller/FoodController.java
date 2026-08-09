package teamwedding.Weddingp1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamwedding.Weddingp1.Entity.Food;
import teamwedding.Weddingp1.Service.FoodService;

import java.util.List;

@RestController
@RequestMapping("/Food")
@CrossOrigin(origins = "http://localhost:3000")
public class FoodController {

    @Autowired
    private FoodService foodservice;

    // INSERT FOOD
    @PostMapping("/insert/{wid}")
    public Food insertdata(
            @PathVariable Long wid,
            @RequestBody Food food) {

        return foodservice.insertdata(food, wid);
    }

    // FETCH ALL FOOD
    @GetMapping("/fetch")
    public List<Food> findAll() {
        return foodservice.findAll();
    }

    // FETCH FOOD BY ID
    @GetMapping("/fetch/{fid}")
    public Food findById(@PathVariable Long fid) {
        return foodservice.findById(fid);
    }

    // UPDATE FOOD
    @PutMapping("/update/{fid}")
    public Food updatedata(
            @PathVariable Long fid,
            @RequestBody Food food) {

        return foodservice.updatedata(fid, food);
    }

    // DELETE FOOD
    @DeleteMapping("/delete/{fid}")
    public String deletedata(@PathVariable Long fid) {

        return foodservice.deletedata(fid);
    }
}
