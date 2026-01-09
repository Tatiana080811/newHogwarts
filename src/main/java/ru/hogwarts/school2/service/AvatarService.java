package ru.hogwarts.school2.service;

import org.springframework.web.multipart.MultipartFile;
import ru.hogwarts.school2.model.Avatar;

import java.io.IOException;

public interface AvatarService {
    void uploadAvatar (Long studentId, MultipartFile avatarFile) throws IOException;
    Avatar findAvatar (Long studentID);
}
