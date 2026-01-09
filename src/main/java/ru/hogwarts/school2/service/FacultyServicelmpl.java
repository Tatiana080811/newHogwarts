package ru.hogwarts.school2.service;

import org.springframework.stereotype.Service;
import ru.hogwarts.school2.model.Faculty;
import ru.hogwarts.school2.repositories.FacultyRepository;

import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FacultyServicelmpl implements FacultyService {

    private final FacultyRepository facultyRepository;

    public FacultyServicelmpl(FacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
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

    public List<Faculty> findByColor(String color) {
        return facultyRepository.findAll().stream()
                .filter(faculty -> faculty.getColor().equals(color))
                .collect(Collectors.toList());
    }

    @Override
    public List<Faculty> searchFaculties(String query) { // Здесь важно объявить @Override!
        return facultyRepository.findAllByNameContainingIgnoreCaseOrColorContainingIgnoreCase(query, query);
    }
}