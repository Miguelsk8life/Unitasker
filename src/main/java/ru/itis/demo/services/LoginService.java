package ru.itis.demo.services;


import org.springframework.stereotype.Service;
import ru.itis.demo.dto.UserForm;

@Service
public interface LoginService {
    public boolean verify(UserForm userForm);
}
