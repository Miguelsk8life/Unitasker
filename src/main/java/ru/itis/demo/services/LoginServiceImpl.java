package ru.itis.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.itis.demo.dto.UserForm;
import ru.itis.demo.repositories.UserRepository;

@Component
public class LoginServiceImpl implements LoginService {

    @Autowired
    UserRepository userRepository;

    @Override
    public boolean verify(UserForm userForm) {
       return userRepository.findByEmail(userForm.getEmail()).isPresent();
    }
}
