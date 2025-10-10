// package com.example.Quiz.Hub.repository;

// import org.springframework.data.jpa.repository.JpaRepository;

// import com.example.Quiz.Hub.model.User;

// public interface UserRepository  extends JpaRepository<User, Long> {
      
// }
package com.example.Quiz.Hub.repository;

import com.example.Quiz.Hub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
}
