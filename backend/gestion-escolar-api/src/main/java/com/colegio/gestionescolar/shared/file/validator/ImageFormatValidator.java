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

    public void validate(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new UnsupportedMediaTypeException("Debes proporcionar una imagen.");
        }

        String contentType = file.getContentType();

        if (contentType == null ||
                !ALLOWED_CONTENT_TYPES.contains(contentType.toLowerCase())) {

            throw new UnsupportedMediaTypeException(
                    "Formato no permitido. Solo se aceptan JPG, JPEG y PNG."
            );
        }
    }
}
