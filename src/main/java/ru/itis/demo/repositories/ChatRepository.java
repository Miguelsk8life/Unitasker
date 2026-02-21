package ru.itis.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.demo.models.Chat;

public interface ChatRepository extends JpaRepository<Chat, Long> {
    Chat findByUserId(Long userId);
}
