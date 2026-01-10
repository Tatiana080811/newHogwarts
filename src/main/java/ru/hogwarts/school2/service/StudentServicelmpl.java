package ru.hogwarts.school2.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import ru.hogwarts.school2.model.Student;
import org.springframework.stereotype.Service;
import ru.hogwarts.school2.repositories.StudentRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Service
public class StudentServicelmpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServicelmpl(StudentRepository studentRepository) {

        this.studentRepository = studentRepository;
    }

    @GetMapping("/slow-sum")
    public int slowSumEndpoint() {
        return IntStream.rangeClosed(1, 1_000_000).sum();
    }

    @GetMapping("/parallel-sum")
    public int parallelSumEndpoint() {
        return IntStream.rangeClosed(1, 1_000_000).parallel().sum();
    }

    @GetMapping("/fast-sum")
    public int fastSumEndpoint() {
        return (1_000_000 * (1_000_000 + 1)) / 2;
    }

    @GetMapping("/names-start-with-A")
    public ResponseEntity<List<String>> getStudentsNamesStartWithA() {

        List<Student> students = studentRepository.findAll();

        List<String> result = students.stream()
                .filter(student -> student.getFirstName().startsWith("A"))
                .map(student -> student.getFirstName().toUpperCase())
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    @GetMapping("/average-age")
    public double getAverageAge() {
        List<Student> allStudents = studentRepository.findAll();

        if (allStudents.isEmpty()) {
            return 0.0;
        }
        long totalAge = allStudents.stream()
                .mapToLong(Student::getAge)
                .sum();

        double averageAge = (double) totalAge / allStudents.size();

        return averageAge;
    }


    @Override
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public Student findStudent(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Student editStudent(Long id, Student student) {
        return studentRepository.save(student);
    }
    @Override
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public boolean deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }

    @Override
    public long getTotalCount() {
        return studentRepository.count();
    }

    @Override
    public List<Student> getLastFiveStudents() {
        return studentRepository.findTop5ByOrderByIdDesc();
    }

    @Override
    public List<Student> getStudentsByAge(int minAge, int maxAge) {
        return studentRepository.findAll().stream()
                .filter(student -> student.getAge() >= minAge && student.getAge() <= maxAge)
                .collect(Collectors.toList());
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}

