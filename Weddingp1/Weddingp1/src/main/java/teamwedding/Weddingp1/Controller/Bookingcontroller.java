package teamwedding.Weddingp1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamwedding.Weddingp1.Entity.Bookings;
import teamwedding.Weddingp1.Service.Bookingservice;

import java.util.List;

@RestController
@RequestMapping("/Booking")
public class Bookingcontroller {
    @Autowired
    Bookingservice bs;
    @CrossOrigin(origins = "http://localhost:3000")
    @PostMapping("/insert/{wid}/{vendorid}")
    public Bookings insertdata(@PathVariable Long wid, Long vendorid, @RequestBody Bookings bookings)
    {
        return bs.insertdata(wid,vendorid,bookings);
    }
    @GetMapping("/count")
    public long getUserCount() {
        return bs.getUserCount();
    }
    @GetMapping("/fetch")
    public List<Bookings>fetchdata()
    {
        return bs.fetchdata();
    }
    @GetMapping("/fetch/{bid}")
    public Bookings fetchbyid(@PathVariable Long bid)
    {
        return bs.fetchbyid(bid);
    }
    @PutMapping("/update{bid}")
    public Bookings updatedata(@PathVariable Long bid,@RequestBody Bookings bookings)
    {
        return bs.updatedata(bid,bookings);
    }
    @DeleteMapping("/delete/{bid}")
    public String deletedata(@PathVariable Long bid)
    {
        return bs.deletedata(bid);
    }

}
