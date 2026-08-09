package teamwedding.Weddingp1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import teamwedding.Weddingp1.Entity.Vendor;
import teamwedding.Weddingp1.Repositotary.VendorRepo;

import java.util.List;
@Service
public class VendorService {
    @Autowired
    private VendorRepo vendorRepo;
    public Vendor insert(Vendor vendor)
    {
        return vendorRepo.save(vendor);
    }

    public List<Vendor> get()
    {
        return vendorRepo.findAll();
    }

    public Vendor getbyid(Long id)
    {
        return vendorRepo.findById(id).orElse(null);
    }
    public long getUserCount() {
        return vendorRepo.count();
    }


    public Vendor update(Long id, Vendor vendor)
    {
        Vendor v= vendorRepo.findById(id).orElse(null);
        v.setVendorid(vendor.getVendorid());
        v.setVendorname(vendor.getVendorname());
        v.setVendorcategory(vendor.getVendorcategory());
        v.setVendorcity(vendor.getVendorcity());
        v.setVendorcontact(vendor.getVendorcontact());
        v.setVendortrust_score(vendor.getVendortrust_score());
        v.setVendoravailability(vendor.getVendoravailability());
        v.setVendorbackup(vendor.getVendorbackup());
        v.setVendorstatus(vendor.getVendorstatus());
        return vendorRepo.save(v);
    }

    public String delete(Long Vendorid)
    {
        vendorRepo.deleteById(Vendorid);
        return "successfully deleted";
    }
}


