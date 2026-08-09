package teamwedding.Weddingp1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamwedding.Weddingp1.Entity.Budget;
import teamwedding.Weddingp1.Service.BudgetService;

import java.util.List;

@RestController
    @RequestMapping("/Budget")
    public class BudgetController {

        @Autowired
        private BudgetService budgetService;
    @CrossOrigin(origins = "http://localhost:3000")
        // Insert Budget
        @PostMapping("/insert/{wid}")
        public Budget insertdata(@PathVariable Long wid,
                                 @RequestBody Budget budget) {
            return budgetService.insertdata(budget, wid);
        }

        // Fetch All Budgets
        @GetMapping("/fetch")
        public List<Budget> findAll() {
            return budgetService.findAll();
        }

        // Update Budget
        @PutMapping("/update/{bid}")
        public Budget updatedata(@PathVariable Long bid,
                                 @RequestBody Budget budget) {
            return budgetService.updatedata(bid, budget);
        }

        // Delete Budget
        @DeleteMapping("/delete/{bid}")
        public String deletedata(@PathVariable Long bid) {
            return budgetService.deletedata(bid);
        }
    }

