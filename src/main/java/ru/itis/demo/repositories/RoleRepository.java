package ru.itis.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.demo.models.Role;
import ru.itis.demo.models.User;


public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}
