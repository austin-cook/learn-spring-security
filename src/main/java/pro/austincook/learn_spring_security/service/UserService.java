package pro.austincook.learn_spring_security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import pro.austincook.learn_spring_security.dataaccess.UserRepository;
import pro.austincook.learn_spring_security.model.entity.UserEntity;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JWTService jwtService;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    public UserEntity register(UserEntity user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // hash the password
        return userRepository.save(user);
    }

    public String verify(UserEntity userEntity) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userEntity.getUsername(), userEntity.getPassword()));

        if (authentication.isAuthenticated())
            return jwtService.generateToken(userEntity.getUsername());
        return "Failed";
    }
}
