package teamwedding.Weddingp1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import teamwedding.Weddingp1.Entity.Vendor;
import teamwedding.Weddingp1.Service.VendorService;

import java.util.List;
@RestController
@RequestMapping("/Vendor")

public class VendorController {
    @Autowired
    private VendorService vendorService;
    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/count")
    public long getUserCount() {
        return vendorService.getUserCount();
    }

    @PostMapping("/insert")
    public Vendor insert(@RequestBody Vendor vendor)
    {
        return vendorService.insert(vendor);
    }
    @GetMapping("/fetch")
    public List<Vendor> get()
    {
        return vendorService.get();
    }
    @GetMapping("/fetch/{id}")
    public Vendor getbyid(@PathVariable Long id)
    {
        return vendorService.getbyid(id);
    }
    @PutMapping("/update/{id}")
    public Vendor update(@PathVariable Long id,@RequestBody Vendor vendor)
    {
        return vendorService.update(id,vendor);
    }
    @DeleteMapping("/delete/{id}")
    public String del(@PathVariable Long id)
    {
        return vendorService.delete(id);
    }
}


