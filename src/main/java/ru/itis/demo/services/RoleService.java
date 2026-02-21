package ru.itis.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ru.itis.demo.models.Role;
import ru.itis.demo.models.User;
import ru.itis.demo.repositories.RoleRepository;
import ru.itis.demo.repositories.UserRepository;

import java.util.HashSet;
import java.util.Optional;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    public void createRole(String roleName) {
        Role role = new Role();
        role.setName(roleName);
        roleRepository.save(role);

    }

    public void addRoleToUser(String username, String roleName) {
        Optional<User> user = userRepository.findByUsername(username);
        Role role = roleRepository.findByName(roleName);
        if(user.isPresent()){
            if(user.get().getRoles()==null){
                user.get().setRoles(new HashSet<>());
            }
            user.get().getRoles().add(role);
            userRepository.save(user.get());
        }
        else {
            throw new UsernameNotFoundException("User not found : " + username);
        }
    }
}
