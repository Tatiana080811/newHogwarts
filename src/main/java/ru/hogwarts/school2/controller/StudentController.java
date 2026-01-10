package ru.hogwarts.school2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import ru.hogwarts.school2.model.Student;
import ru.hogwarts.school2.service.StudentService;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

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
        Student student = studentService.findStudent(id);
        if (student == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Student> editStudent(@RequestBody Student student, @PathVariable Long id) {
        Student foundStudent = studentService.editStudent(id, student);
        if (foundStudent == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(foundStudent);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/total-count")
    public ResponseEntity<Long> getTotalCount() {
        return new ResponseEntity<>(studentService.getTotalCount(), HttpStatus.OK);
    }

    @GetMapping("/last-five-students")
    public ResponseEntity<List<Student>> getLastFiveStudents() {
        return new ResponseEntity<>(studentService.getLastFiveStudents(), HttpStatus.OK);
    }

    @GetMapping("/print-parallel")
    public String printStudentsParallel() throws Exception {
        List<Student> students = studentService.getAllStudents();

        if (students.size() < 6) {
            return "Недостаточно студентов для демонстрации";
        }

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Runnable mainTask = () -> {
            System.out.println(students.get(0).getFirstName());
            System.out.println(students.get(1).getFirstName());
        };

        Future<?> future1 = executorService.submit(() -> {
            System.out.println(students.get(2).getFirstName());
            System.out.println(students.get(3).getFirstName());
        });

        Future<?> future2 = executorService.submit(() -> {
            System.out.println(students.get(4).getFirstName());
            System.out.println(students.get(5).getFirstName());
        });

        future1.get();
        future2.get();

        executorService.shutdown();

        return "Имена выведены!";
    }

    @GetMapping("/by-age/{min}/{max}")
    public ResponseEntity<List<Student>> getStudentsByAge(
            @PathVariable("min") int minAge,
            @PathVariable("max") int maxAge
    ) {
        return new ResponseEntity<>(studentService.getStudentsByAge(minAge, maxAge), HttpStatus.OK);
    }

    @GetMapping("/print-synchronized")
    public String printStudentsSynchronized() {
        List<Student> students = studentService.getAllStudents();

        if (students.size() < 6) {
            return "Необходимо минимум шесть студентов.";
        }

        ExecutorService executorService = Executors.newFixedThreadPool(2);


        synchronized (this) {
            System.out.println(students.get(0).getFirstName());
            System.out.println(students.get(1).getFirstName());
        }


        executorService.execute(() -> {
            synchronized (this) {
                System.out.println(students.get(2).getFirstName());
                System.out.println(students.get(3).getFirstName());
            }
        });


        executorService.execute(() -> {
            synchronized (this) {
                System.out.println(students.get(4).getFirstName());
                System.out.println(students.get(5).getFirstName());
            }
        });

        executorService.shutdown();

        return "Студенты успешно распечатаны.";
    }

}