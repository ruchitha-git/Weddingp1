package teamwedding.Weddingp1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import teamwedding.Weddingp1.Entity.Users11;
import teamwedding.Weddingp1.Repositotary.Users11Repo;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import teamwedding.Weddingp1.DTO.LoginRequest;
import teamwedding.Weddingp1.DTO.LoginResponse;
import teamwedding.Weddingp1.JWTService;

@Service
public class Users11Service {

    @Autowired
    private Users11Repo usersRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTService jwtService;
    public LoginResponse login(LoginRequest request) {

        Users11 user = usersRepo
                .findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {

            return new LoginResponse(
                    "Login Failed",
                    null,
                    null,
                    null
            );

        }

        boolean match = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!match) {

            return new LoginResponse(
                    "Login Failed",
                    null,
                    null,
                    null
            );

        }

        String token =
                jwtService.generateToken(user.getEmail());

        return new LoginResponse(

                "Login Successful",

                token,

                user.getRole(),

                user.getName()

        );

    }


    public long getUserCount() {
        return usersRepo.count();
    }


    public List<Users11> getuserdetails() {
        return usersRepo.findAll();
    }


    public Users11 getuserdetailsbyid(Long uid) {

        return usersRepo
                .findById(uid)
                .orElse(null);
    }


    // ============================================================
    // REGISTER USER
    // ============================================================

    public Users11 insertdata(Users11 user) {

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        user.setCreatedAt(LocalDateTime.now());

        return usersRepo.save(user);
    }

    // ============================================================
    // UPDATE USER
    // ============================================================

    public Users11 updatedata(
            Long uid,
            Users11 user) {

        Users11 existingUser =
                usersRepo
                        .findById(uid)
                        .orElse(null);

        if (existingUser == null) {
            return null;
        }

        existingUser.setName(
                user.getName()
        );

        existingUser.setEmail(
                user.getEmail()
        );

        existingUser.setPhonenum(
                user.getPhonenum()
        );

        existingUser.setRole(
                user.getRole()
        );

        // Encrypt only if new password is provided
        if (user.getPassword() != null
                && !user.getPassword().isBlank()) {

            existingUser.setPassword(
                    passwordEncoder.encode(
                            user.getPassword()
                    )
            );
        }

        return usersRepo.save(
                existingUser
        );
    }


    // ============================================================
    // DELETE USER
    // ============================================================

    public String deletedata(Long uid) {

        if (!usersRepo.existsById(uid)) {

            return "User not found";
        }

        usersRepo.deleteById(uid);

        return "User deleted successfully";
    }
}