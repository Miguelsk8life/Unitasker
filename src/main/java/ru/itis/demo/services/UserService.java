package ru.itis.demo.services;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ru.itis.demo.dto.UserDto;
import ru.itis.demo.models.User;
import ru.itis.demo.repositories.UserRepository;

import java.util.List;
import java.util.Optional;


@Service
public class UserService {

    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findUserByUsername(String username) {
        return  userRepository.findByUsername(username);
    }

    public void saveUser(User user) {
        //user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    public Optional<User> findById(Long id){
        return userRepository.findById(id);
    }

    public Optional<User> findUserByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public boolean existsUserByUsername(String username){
        return userRepository.existsByUsername(username);
    }

    public boolean existsUserByEmail(String email){
        return userRepository.existsByEmail(email);
    }

    public List<String> findUsernames(){
        return userRepository.findAllUsernamesByIsVerifiedTrue();
    }



}
