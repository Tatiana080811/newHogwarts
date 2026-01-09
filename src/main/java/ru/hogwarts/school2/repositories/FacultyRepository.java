package ru.hogwarts.school2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.hogwarts.school2.model.Faculty;

import java.util.List;

public interface FacultyRepository extends JpaRepository <Faculty, Long> {
    List<Faculty> findByNameContainingIgnoreCaseOrColorContainingIgnoreCase(String name, String color);

    List<Faculty> findAllByNameContainingIgnoreCaseOrColorContainingIgnoreCase(String query, String query1);

    List<Faculty> findByColor(String color);
}