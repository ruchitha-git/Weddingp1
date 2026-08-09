package teamwedding.Weddingp1;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UsersService implements UserDetailsService {
    @Autowired
    UsersRepo usersRepo;
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(15);

    public Users insert(Users users) {
        users.setPassword(encoder.encode(users.getPassword()));
        return usersRepo.save(users);
    }

    public List<Users> fetch() {
        return usersRepo.findAll();
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users obj2=usersRepo.findByUsername(username);
        return new UserDetails1(obj2);
    }
}

