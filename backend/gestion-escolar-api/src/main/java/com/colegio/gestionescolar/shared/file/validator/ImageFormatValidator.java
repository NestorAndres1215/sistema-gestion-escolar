package com.colegio.gestionescolar.shared.file.validator;

import com.colegio.gestionescolar.shared.exception.file.UnsupportedMediaTypeException;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.Set;

@Component
public class ImageFormatValidator {

    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of(
            "image/jpeg",
            "image/jpg",
            "image/png",
            "image/jfif"
    );

    public boolean validate(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            return false;
        }

        String contentType = file.getContentType();

        return contentType != null
                && ALLOWED_CONTENT_TYPES.contains(contentType.toLowerCase());
    }
}
