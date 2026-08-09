package teamwedding.Weddingp1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import teamwedding.Weddingp1.Entity.Budget;
import teamwedding.Weddingp1.Entity.Wedding;
import teamwedding.Weddingp1.Repositotary.BudgetRepositry;
import teamwedding.Weddingp1.Repositotary.WeddingRepo;

import java.util.List;

@Service
public class BudgetService {

    @Autowired
    private BudgetRepositry budgetRepositry;

    @Autowired
    private WeddingRepo weddingRepo;

    // Calculate Predicted Expense
    private Double calculatePredictedExpense(Wedding wedding) {

        return wedding.getVenue_cost()
                + wedding.getDecoration_cost()
                + wedding.getPhotography_cost()
                + wedding.getOther_cost();
    }

    // Calculate Budget Status and Savings Suggestion
    private void calculateBudget(Budget budget, Double predictedExpense) {

        budget.setPredicated_expense(predictedExpense);

        if (budget.getTotal_budget() >= predictedExpense) {

            Double savings = budget.getTotal_budget() - predictedExpense;

            budget.setBudget_status("Under Budget");
            budget.setSavings_suggestion("You can save ₹" + savings);

        } else {

            Double extra = predictedExpense - budget.getTotal_budget();

            budget.setBudget_status("Over Budget");
            budget.setSavings_suggestion("Reduce expenses by ₹" + extra);
        }
    }

    // INSERT
    public Budget insertdata(Budget budget, Long wid) {

        Wedding wedding = weddingRepo.findById(wid)
                .orElseThrow(() -> new RuntimeException("Wedding not found"));

        Double predictedExpense = calculatePredictedExpense(wedding);

        calculateBudget(budget, predictedExpense);

        budget.setWedding(wedding);

        return budgetRepositry.save(budget);
    }

    // FETCH ALL
    public List<Budget> findAll() {

        return budgetRepositry.findAll();
    }


    // UPDATE
    public Budget updatedata(Long bid, Budget budget) {

        Budget existingBudget = budgetRepositry.findById(bid)
                .orElseThrow(() -> new RuntimeException("Budget not found"));

        existingBudget.setTotal_budget(budget.getTotal_budget());

        Wedding wedding = existingBudget.getWedding();

        Double predictedExpense = calculatePredictedExpense(wedding);

        calculateBudget(existingBudget, predictedExpense);

        return budgetRepositry.save(existingBudget);
    }

    // DELETE
    public String deletedata(Long bid) {

        Budget budget = budgetRepositry.findById(bid)
                .orElseThrow(() -> new RuntimeException("Budget not found"));

        budgetRepositry.delete(budget);

        return "Budget Deleted Successfully";
    }
}


