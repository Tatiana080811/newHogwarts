package ru.hogwarts.school2.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import ru.hogwarts.school2.model.Faculty;
import ru.hogwarts.school2.repositories.FacultyRepository;

import javax.transaction.Transactional;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class FacultyServiceImpl implements FacultyService {

    private final FacultyRepository facultyRepository;

    public FacultyServiceImpl(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    // Метод теперь обращается к repository напрямую
    @GetMapping("/longest-name")
    public ResponseEntity<String> getLongestFacultyName() {
        List<Faculty> faculties = facultyRepository.findAll(); // Используем метод findAll() из репозитория

        Optional<Faculty> longestFaculty = faculties.stream()
                .max(Comparator.comparingInt(f -> f.getName().length()));

        return longestFaculty.map(faculty -> ResponseEntity.ok(faculty.getName()))
                .orElse(ResponseEntity.noContent().build());
    }

    @Override
    public Faculty addFaculty(Faculty faculty) {
        return facultyRepository.save(faculty);
    }

    @Override
    public Faculty findFaculty(Long id) {
        return facultyRepository.findById(id).orElse(null);
    }

    @Transactional
    @Override
    public Faculty editFaculty(Long id, Faculty updatedFaculty) {
        if (!facultyRepository.existsById(id)) {
            throw new IllegalArgumentException("Факультет с таким ID не найден.");
        }
        updatedFaculty.setId(id);
        return facultyRepository.save(updatedFaculty);
    }

    @Transactional
    @Override
    public boolean deleteFaculty(Long id) {
        if (!facultyRepository.existsById(id)) {
            return false;
        }
        facultyRepository.deleteById(id);
        return true;
    }

    @Override
    public List<Faculty> findByColor(String color) {
        return facultyRepository.findByColor(color);
    }

    @Override
    public List<Faculty> searchFaculties(String query) {
        return facultyRepository.findAllByNameContainingIgnoreCaseOrColorContainingIgnoreCase(query, query);
    }

    @Override
    public List<Faculty> findAllFaculty() {
        return facultyRepository.findAll();
    }
}