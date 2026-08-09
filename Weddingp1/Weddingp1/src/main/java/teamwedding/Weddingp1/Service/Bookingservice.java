package teamwedding.Weddingp1.Service;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import teamwedding.Weddingp1.Entity.Bookings;
import teamwedding.Weddingp1.Repositotary.Bookingrepo;
import teamwedding.Weddingp1.Repositotary.VendorRepo;
import teamwedding.Weddingp1.Repositotary.WeddingRepo;

import java.util.List;

@Service
public class Bookingservice {
    @Autowired
    Bookingrepo br;
    @Autowired
    WeddingRepo weddingRepo;
    @Autowired
    VendorRepo vendorRepo;
    public long getUserCount() {
        return br.count();
    }

    public Bookings insertdata(Long wid,long vendorid,Bookings bookings)
    {
        return br.save(bookings);
    }
    public List<Bookings> fetchdata(){
        return br.findAll();
    }
    public Bookings fetchbyid(Long bid)
    {
        return br.findById(bid).orElse(null);
    }
    public Bookings updatedata(Long bid,Bookings bookings)
    {
        Bookings b=br.findById(bid).orElse(null);
        b.setWedding(bookings.getWedding());
        b.setVendor(bookings.getVendor());
        b.setBookingdate(bookings.getBookingdate());
        b.setAmount(bookings.getAmount());
        b.setStatus(bookings.getStatus());
        return br.save(b);
    }
    public String deletedata(Long bid)
    {
        br.deleteById(bid);
        return "data deleted successfully";
    }


}
