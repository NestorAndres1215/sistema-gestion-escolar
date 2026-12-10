package com.colegio.gestionescolar.modules.file.domain.port.usecase;

import com.colegio.gestionescolar.modules.file.application.dto.response.WebpConversionResponse;
import org.springframework.web.multipart.MultipartFile;

public interface ImageConverterUseCase {

    WebpConversionResponse convertToWebp(MultipartFile file, Integer quality);

}