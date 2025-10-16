package dev.project.spring_boot.Service;

import dev.project.spring_boot.Repository.UserRepository;
import dev.project.spring_boot.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public String Register(User user){
        Optional<User> exist=userRepository.findByEmail(user.getEmail());
        if(exist.isPresent()){
            return "User already exists";
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User Registered Successfully";
    }

    public String Login(String username,String password){
        Optional<User> userOpt=userRepository.findByEmail(username);
        if(userOpt.isPresent()){
            User user=userOpt.get();
            if(passwordEncoder.matches(password,user.getPassword())){
                return "Login Successful";
            }
        }
        return "Invalid Username or Password";
    }

}
