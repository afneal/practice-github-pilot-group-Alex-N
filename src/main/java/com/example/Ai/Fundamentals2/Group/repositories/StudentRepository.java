
package com.example.Ai.Fundamentals2.Group.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Ai.Fundamentals2.Group.models.Student;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByName(String name);
}
