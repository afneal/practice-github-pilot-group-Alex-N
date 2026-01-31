package com.example.Ai.Fundamentals2.Group.repositories;

import com.example.Ai.Fundamentals2.Group.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Ai.Fundamentals2.Group.models.Teacher;
import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    Optional<Teacher> findByName(String name);
}
