package rhjihan.github.io.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import rhjihan.github.io.ecommerce.model.Users;
import rhjihan.github.io.ecommerce.model.UserPrincipal;
import rhjihan.github.io.ecommerce.repository.UserRepo;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = userRepo.findByUsername(username);

        if (users == null) {
            throw new UsernameNotFoundException("user not found");
        }

        return new UserPrincipal(users);
    }
}
