package ru.hogwarts.school2.service;

import ru.hogwarts.school2.model.Student;
import java.util.List;

public interface StudentService {
    Student addStudent(Student student);

    Student findStudent(Long id);

    Student editStudent(Long id, Student student);

    Student createStudent(Student student);

    List<Student> getLastFiveStudents();

    List<Student> getAllStudents();

    List<Student> getStudentsByAge(int minAge, int maxAge);

    boolean deleteStudent(Long id);

    long getTotalCount();
}
