package pro.austincook.learn_spring_security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pro.austincook.learn_spring_security.model.CustomUserDetails;
import pro.austincook.learn_spring_security.model.entity.UserEntity;
import pro.austincook.learn_spring_security.dataaccess.UserRepository;

// Purpose of UserDetailsService:
// - Has a single method
// - Finds the user the client is trying to use
// - Wraps the found user record in a UserDetails object so Spring can Authenticate/Authorize
@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    // NOTE - the String username can be the Firebase UID
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity userEntity = userRepository.findByUsername(username);

        if (userEntity == null) {
            System.out.println("User Not Found");
            throw new UsernameNotFoundException("User Not Found");
        }

        return new CustomUserDetails(userEntity);
    }
}
