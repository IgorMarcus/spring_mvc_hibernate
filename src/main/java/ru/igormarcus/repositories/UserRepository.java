package ru.igormarcus.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.igormarcus.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
