package ru.hogwarts.school2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import ru.hogwarts.school2.model.Avatar;
import ru.hogwarts.school2.repositories.AvatarRepository;
import ru.hogwarts.school2.repositories.StudentRepository;
import ru.hogwarts.school2.service.AvatarService;
import ru.hogwarts.school2.service.StudentService;
import ru.hogwarts.school2.service.StudentServicelmpl;
import ru.hogwarts.school2.model.Student;
import ru.hogwarts.school2.controller.StudentController;




import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentInfo(@PathVariable Long id) {
        Student student = studentService.findStudent(id); // Объявляем переменную
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    @PutMapping("{id}")
    public ResponseEntity<Student> editStudent(@RequestBody Student student,
                                               @PathVariable Long id) {
        Student foundStudent = studentService.editStudent(id, student);
        if (foundStudent == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.ok(foundStudent);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/total-count")
    public ResponseEntity<Long> getTotalCount() {
        return new ResponseEntity<>(studentRepository.countAllStudents(), HttpStatus.OK);
    }

    @GetMapping("/average-age")
    public ResponseEntity<Double> getAverageAge() {
        Double avgAge = studentRepository.averageStudentAge();
        if (avgAge == null) {
            return new ResponseEntity<>(0.0, HttpStatus.OK);
        }
        return new ResponseEntity<>(avgAge, HttpStatus.OK);
    }

    @GetMapping("/last-five-students")
    public ResponseEntity<List<Student>> getLastFiveStudents() {
        return new ResponseEntity<>(studentRepository.findTop5LatestStudents(), HttpStatus.OK);
    }

    @Autowired
    private StudentRepository studentRepository;
    public List<Student> getStudentsByAge(@PathVariable("min") int minAge,
                                          @PathVariable("max") int maxAge) {
        return studentRepository.findByAgeBetween(minAge, maxAge);
    }

}

