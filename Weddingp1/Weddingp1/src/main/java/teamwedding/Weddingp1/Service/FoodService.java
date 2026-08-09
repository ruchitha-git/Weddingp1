package teamwedding.Weddingp1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import teamwedding.Weddingp1.Entity.Food;
import teamwedding.Weddingp1.Entity.Wedding;
import teamwedding.Weddingp1.Repositotary.FoodRepositry;
import teamwedding.Weddingp1.Repositotary.WeddingRepo;

import java.util.List;

@Service
public class FoodService {

    @Autowired
    private FoodRepositry foodRepositry;

    @Autowired
    private WeddingRepo weddingRepo;

    // INSERT FOOD
    public Food insertdata(Food food, Long wid) {

        Wedding wedding = weddingRepo.findById(wid)
                .orElseThrow(() ->
                        new RuntimeException("Wedding not found with ID: " + wid));

        Long totalCost =
                (food.getVeg_count() * food.getVeg_plate_cost())
                        +
                        (food.getNon_veg_count() * food.getNon_veg_plate_cost());

        food.setEstimated_food_cost(totalCost);
        food.setWedding(wedding);

        return foodRepositry.save(food);
    }

    // FETCH ALL FOOD
    public List<Food> findAll() {
        return foodRepositry.findAll();
    }

    // FETCH FOOD BY ID
    public Food findById(Long fid) {

        return foodRepositry.findById(fid)
                .orElseThrow(() ->
                        new RuntimeException("Food not found with ID: " + fid));
    }

    // UPDATE FOOD
    public Food updatedata(Long fid, Food food) {

        Food existingFood = foodRepositry.findById(fid)
                .orElseThrow(() ->
                        new RuntimeException("Food not found with ID: " + fid));

        existingFood.setQuest_count(food.getQuest_count());
        existingFood.setVeg_count(food.getVeg_count());
        existingFood.setNon_veg_count(food.getNon_veg_count());
        existingFood.setVeg_plate_cost(food.getVeg_plate_cost());
        existingFood.setNon_veg_plate_cost(food.getNon_veg_plate_cost());

        Long totalCost =
                (existingFood.getVeg_count()
                        * existingFood.getVeg_plate_cost())
                        +
                        (existingFood.getNon_veg_count()
                                * existingFood.getNon_veg_plate_cost());

        existingFood.setEstimated_food_cost(totalCost);

        return foodRepositry.save(existingFood);
    }

    // DELETE FOOD
    public String deletedata(Long fid) {

        if (!foodRepositry.existsById(fid)) {
            throw new RuntimeException(
                    "Food not found with ID: " + fid);
        }

        foodRepositry.deleteById(fid);

        return "Food deleted successfully.";
    }
}