package teamwedding.Weddingp1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import teamwedding.Weddingp1.Entity.Users11;
import teamwedding.Weddingp1.Service.Users11Service;
import teamwedding.Weddingp1.DTO.LoginRequest;
import teamwedding.Weddingp1.DTO.LoginResponse;

import java.util.List;

@RestController
@RequestMapping("/User11")
@CrossOrigin(origins = "http://localhost:3000")
public class Users11Controller {

    @Autowired
    private Users11Service userService;
    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return userService.login(request);

    }


    // ==========================================
    // GET ALL USERS
    // ==========================================

    @GetMapping("/fetch")
    public List<Users11> getuserdetails() {

        return userService.getuserdetails();

    }


    // ==========================================
    // GET USER COUNT
    // ==========================================

    @GetMapping("/count")
    public long getUserCount() {

        return userService.getUserCount();

    }


    // ==========================================
    // GET USER BY ID
    // ==========================================

    @GetMapping("/fetch/{uid}")
    public Users11 getuserdetailsbyid(
            @PathVariable Long uid) {

        return userService
                .getuserdetailsbyid(uid);

    }


    // ==========================================
    // CREATE USER
    // ==========================================

    @PostMapping("/insert")
    public Users11 insertdata(
            @RequestBody Users11 user) {

        return userService
                .insertdata(user);

    }


    // ==========================================
    // UPDATE USER
    // ==========================================

    @PutMapping("/update/{uid}")
    public Users11 updatedata(
            @PathVariable Long uid,
            @RequestBody Users11 user) {

        return userService
                .updatedata(uid, user);

    }


    // ==========================================
    // DELETE USER
    // ==========================================

    @DeleteMapping("/delete/{uid}")
    public String deletedata(
            @PathVariable Long uid) {

        return userService
                .deletedata(uid);

    }

}