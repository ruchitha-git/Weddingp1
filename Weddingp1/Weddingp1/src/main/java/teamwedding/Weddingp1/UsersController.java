package teamwedding.Weddingp1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UsersController {

    @Autowired
    private UsersService usersService;


    // ==========================================
    // GET ALL USERS
    // ==========================================

    @GetMapping("/fetch")
    public List<Users> fetch() {

        return usersService.fetch();
    }


    // ==========================================
    // INSERT USER
    // ==========================================

    @PostMapping("/insert")
    public Users insert(
            @RequestBody Users users) {

        return usersService.insert(users);
    }
}