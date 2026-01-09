package ru.hogwarts.school2.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import ru.hogwarts.school2.model.Faculty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import ru.hogwarts.school2.service.FacultyService;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/faculty")
public class FacultyController {

    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService) {
        this.facultyService = facultyService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Faculty> createFaculty(@RequestBody Faculty faculty) {
        Faculty savedFaculty = facultyService.addFaculty(faculty);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedFaculty);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Faculty> getFacultyInfo(@PathVariable Long id) {
        Faculty faculty = facultyService.findFaculty(id);
        if (faculty == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(faculty);
    }


    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Faculty> editFaculty(@PathVariable Long id, @RequestBody Faculty faculty) {
        Faculty updatedFaculty = facultyService.editFaculty(id, faculty);
        if (updatedFaculty == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(updatedFaculty);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFaculty(@PathVariable Long id) {
        facultyService.deleteFaculty(id);
        return ResponseEntity.ok().build();
    }


    @GetMapping("/search")
    public List<Faculty> findFacultiesByNameOrColorContains(@RequestParam("query") String query) {
        return facultyService.searchFaculties(query);
    }


    @GetMapping("/longest-name")
    public ResponseEntity<String> getLongestFacultyName() {
        List<Faculty> faculties = facultyService.findAllFaculty();

        Optional<Faculty> longestFaculty = faculties.stream()
                .max(Comparator.comparingInt(f -> f.getName().length()));

        return longestFaculty.map(faculty -> ResponseEntity.ok(faculty.getName()))
                .orElse(ResponseEntity.noContent().build());
    }
}

