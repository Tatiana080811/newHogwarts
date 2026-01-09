package ru.hogwarts.school2.service;

import ru.hogwarts.school2.model.Student;

public interface StudentService {
    Student addStudent(Student student);

    Student findStudent(Long id);

    Student editStudent(Long id, Student student);

    Student createStudent(Student student);

    boolean deleteStudent(Long id);
}
