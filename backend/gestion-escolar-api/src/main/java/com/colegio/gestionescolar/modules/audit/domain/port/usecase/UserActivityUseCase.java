package com.colegio.gestionescolar.modules.audit.domain.port.usecase;

import com.colegio.gestionescolar.modules.audit.application.dto.request.UserActivityRequest;
import com.colegio.gestionescolar.modules.audit.application.dto.response.UserActivityResponse;
import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

public interface UserActivityUseCase {

    Page<UserActivityResponse> findWithFilters(
            String email,
            StateEnum status,
            String action,
            LocalDateTime dateFrom,
            LocalDateTime dateTo,
            int page,
            int size,
            String sort
    );

    UserActivityResponse save (UserActivityRequest userActivityRequest);

    UserActivityResponse findById (Long id);

    void activate (Long id);

    void deactivate (Long id);
}
