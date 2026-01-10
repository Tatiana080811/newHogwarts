package ru.hogwarts.school2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.hogwarts.school2.model.Student;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query(value = "SELECT COUNT(s) FROM Student s")
    long countAllStudents();

    @Query("SELECT COALESCE(AVG(s.age), 0.0) FROM Student s")
    Double averageStudentAge();

    @Query(value = "SELECT s FROM Student s ORDER BY s.id DESC LIMIT 5",
            nativeQuery = true)
    List<Student> findTop5LatestStudents();

    List<Student> findByAgeBetween(int minAge, int maxAge);

    @Query(value = "SELECT s FROM Student s ORDER BY s.id DESC LIMIT 5")
    List<Student> findTop5ByOrderByIdDesc();

}
