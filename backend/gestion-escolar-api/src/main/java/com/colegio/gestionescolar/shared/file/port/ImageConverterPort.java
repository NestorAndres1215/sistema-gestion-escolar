package com.colegio.gestionescolar.shared.file.port;

import org.springframework.web.multipart.MultipartFile;

public interface ImageConverterPort {

    byte[] convertToWebp(MultipartFile file, Integer quality);
}
