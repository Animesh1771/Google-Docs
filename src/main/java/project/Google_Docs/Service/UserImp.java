package project.Google_Docs.Service;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import project.Google_Docs.Entity.User;
import project.Google_Docs.Repository.UserRepository;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserImp implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public User register(String name, String email, String rawPassword) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }
        log.info("userService called successfully");
        System.out.println("hello");
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));
        return userRepository.save(user);
    }
}
