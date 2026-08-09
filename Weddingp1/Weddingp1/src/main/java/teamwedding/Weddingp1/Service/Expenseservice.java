package teamwedding.Weddingp1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import teamwedding.Weddingp1.Entity.Expenses;
import teamwedding.Weddingp1.Repositotary.Expenserepo;
import teamwedding.Weddingp1.Repositotary.WeddingRepo;

import java.util.List;

@Service
public class Expenseservice {
    @Autowired
    Expenserepo er;
    @Autowired
    WeddingRepo weddingRepo;
    public Expenses insertdata(Long wid, Expenses expenses)
    {
        return er.save(expenses);
    }
    public List<Expenses>fetchdata()
    {
        return er.findAll();
    }
    public Expenses fetchbyid(Long eid)
    {
        return er.findById(eid).orElse(null);
    }
    public Expenses updatedata(Long eid,Expenses expenses)
    {
        Expenses e=er.findById(eid).orElse(null);
        e.setWedding(expenses.getWedding());
        e.setCategory(expenses.getCategory());
        e.setAmount(expenses.getAmount());
        e.setExpensedate(expenses.getExpensedate());
        e.setPaymentstatus(expenses.getPaymentstatus());
        return er.save(e);
    }
    public String deletedata(long eid)
    {
        er.deleteById(eid);
        return "data deleted sucessfuly";
    }
}
