package ru.hogwarts.school2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.hogwarts.school2.model.Avatar;
import ru.hogwarts.school2.repositories.AvatarRepository;
import ru.hogwarts.school2.service.AvatarService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@RestController
@RequestMapping("/avatar")
public class AvatarController {

    private final AvatarService avatarService;
    private final AvatarRepository avatarRepository;

    @Autowired
    public AvatarController(AvatarService avatarService, AvatarRepository avatarRepository) {
        this.avatarService = avatarService;
        this.avatarRepository = avatarRepository;
    }

    @PostMapping(value = "/{id}/avatar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadAvatar(@PathVariable Long id, @RequestParam MultipartFile avatar) throws IOException {
        avatarService.uploadAvatar(id, avatar);
        return ResponseEntity.status(HttpStatus.CREATED).build(); // Статус CREATED предпочтительнее OK
    }

    @GetMapping(value = "/{id}/avatar/preview")
    public ResponseEntity<byte[]> downloadAvatarPreview(@PathVariable Long id) {
        Avatar avatar = avatarService.findAvatar(id);
        if (avatar != null && avatar.getData() != null) {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.valueOf(avatar.getMediaType()));
            headers.setContentLength(avatar.getData().length);
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(avatar.getData());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping(value = "/{id}/avatar")
    public ResponseEntity<byte[]> downloadFullAvatar(@PathVariable Long id) throws IOException {
        Avatar avatar = avatarService.findAvatar(id);
        if (avatar != null && avatar.getFilePath() != null) {
            byte[] fileBytes = Files.readAllBytes(Paths.get(avatar.getFilePath()));
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.valueOf(avatar.getMediaType()));
            headers.setContentLength(fileBytes.length);
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(fileBytes);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // новый курс

    @GetMapping
    public Page<Avatar> getAvatarsPaginated(
            @RequestParam(defaultValue = "0") Integer pageNumber,
            @RequestParam(defaultValue = "10") Integer size) {
        Pageable paging = PageRequest.of(pageNumber, size);
        return avatarRepository.findAll(paging);
    }
}


