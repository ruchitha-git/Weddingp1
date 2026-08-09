package teamwedding.Weddingp1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamwedding.Weddingp1.Entity.Expenses;
import teamwedding.Weddingp1.Service.Expenseservice;

import java.util.List;

@RestController
@RequestMapping("/Expenses")
public class Expensecontroller {
    @Autowired
    Expenseservice es;
    @CrossOrigin(origins = "http://localhost:3000")
    @PostMapping("/insert/{wid}")
    public Expenses insertdata(@PathVariable Long wid, @RequestBody Expenses expenses)
    {
        return es.insertdata(wid,expenses);
    }
    @GetMapping("/fetch")
    public List<Expenses>fetchdata()
    {
        return es.fetchdata();
    }
    @GetMapping("/fetch/{eid}")
    public Expenses fetchbyid(@PathVariable Long eid)
    {
        return es.fetchbyid(eid);
    }
    @PostMapping("/update/{eid}")
    public Expenses updatedata(@PathVariable Long eid,@RequestBody Expenses expenses)
    {
        return es.updatedata(eid,expenses);
    }
    @DeleteMapping("/delete/{eid}")
    public String deletedata(@PathVariable Long eid)
    {
        return es.deletedata(eid);
    }
}
