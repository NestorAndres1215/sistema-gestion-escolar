
package com.colegio.gestionescolar.shared.exception;

import com.colegio.gestionescolar.shared.exception.document.DocumentGenerationException;
import com.colegio.gestionescolar.shared.exception.document.DocumentProcessingException;
import com.colegio.gestionescolar.shared.exception.dto.ErrorResponse;
import com.colegio.gestionescolar.shared.exception.dto.ErrorResponseFactory;
import com.colegio.gestionescolar.shared.exception.file.FileSizeExceededException;
import com.colegio.gestionescolar.shared.exception.file.FileStorageException;
import com.colegio.gestionescolar.shared.exception.file.UnsupportedMediaTypeException;
import com.colegio.gestionescolar.shared.exception.general.*;
import com.colegio.gestionescolar.shared.exception.service.MailException;
import com.colegio.gestionescolar.shared.exception.service.ServiceUnavailableException;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final ErrorResponseFactory errorResponseFactory;

    /**
     * Maneja errores cuando no se encuentra un recurso solicitado.
     * HTTP 404 - Not Found.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(
            ResourceNotFoundException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.NOT_FOUND);
    }

    /**
     * Maneja errores cuando se intenta registrar un recurso existente.
     * HTTP 409 - Conflict.
     */
    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleResourceAlreadyExists(
            ResourceAlreadyExistsException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.CONFLICT);
    }

    /**
     * Maneja errores relacionados con reglas de negocio.
     * HTTP 400 - Bad Request.
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusiness(
            BusinessException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja errores cuando el usuario no está autenticado.
     * HTTP 401 - Unauthorized.
     */
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ErrorResponse> handleUnauthorized(
            UnauthorizedException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.UNAUTHORIZED);
    }

    /**
     * Maneja errores cuando el usuario no tiene permisos suficientes.
     * HTTP 403 - Forbidden.
     */
    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ErrorResponse> handleForbidden(
            ForbiddenException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.FORBIDDEN);
    }

    /**
     * Maneja errores cuando se utiliza un método HTTP no permitido.
     * HTTP 405 - Method Not Allowed.
     */
    @ExceptionHandler(MethodNotAllowedException.class)
    public ResponseEntity<ErrorResponse> handleMethodNotAllowed(
            MethodNotAllowedException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.METHOD_NOT_ALLOWED);
    }

    /**
     * Maneja errores cuando se supera el límite de solicitudes.
     * HTTP 429 - Too Many Requests.
     */
    @ExceptionHandler(TooManyRequestsException.class)
    public ResponseEntity<ErrorResponse> handleTooManyRequests(
            TooManyRequestsException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.TOO_MANY_REQUESTS);
    }

    /**
     * Maneja errores cuando un archivo supera el tamaño permitido.
     * HTTP 413 - Payload Too Large.
     */
    @ExceptionHandler(FileSizeExceededException.class)
    public ResponseEntity<ErrorResponse> handleFileSizeExceeded(
            FileSizeExceededException exception) {
        return buildResponse(
                exception.getMessage(),
                HttpStatus.CONTENT_TOO_LARGE
        );
    }
    /**
     * Maneja errores cuando el formato o tipo de contenido no está permitido.
     * HTTP 415 - Unsupported Media Type.
     */
    @ExceptionHandler(UnsupportedMediaTypeException.class)
    public ResponseEntity<ErrorResponse> handleUnsupportedMediaType(
            UnsupportedMediaTypeException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.UNSUPPORTED_MEDIA_TYPE);
    }

    /**
     * Maneja errores al guardar, leer, mover o eliminar archivos.
     * HTTP 500 - Internal Server Error.
     */
    @ExceptionHandler(FileStorageException.class)
    public ResponseEntity<ErrorResponse> handleFileStorage(
            FileStorageException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Maneja errores al generar documentos PDF o Excel.
     * HTTP 500 - Internal Server Error.
     */
    @ExceptionHandler(DocumentGenerationException.class)
    public ResponseEntity<ErrorResponse> handleDocumentGeneration(
            DocumentGenerationException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAuthorizationDenied(
            AuthorizationDeniedException exception) {

        return buildResponse(
                "No tienes permisos para acceder a este recurso",
                HttpStatus.FORBIDDEN
        );
    }

    /**
     * Maneja errores al leer, interpretar o procesar documentos.
     * HTTP 422 - Unprocessable Entity.
     */
    @ExceptionHandler(DocumentProcessingException.class)
    public ResponseEntity<ErrorResponse> handleDocumentProcessing(
            DocumentProcessingException exception) {

        return buildResponse(
                exception.getMessage(),
                HttpStatus.UNPROCESSABLE_CONTENT
        );
    }

    /**
     * Maneja errores al enviar o procesar correos electrónicos.
     * HTTP 500 - Internal Server Error.
     */
    @ExceptionHandler(MailException.class)
    public ResponseEntity<ErrorResponse> handleMail(
            MailException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Maneja errores cuando un servicio no está disponible temporalmente.
     * HTTP 503 - Service Unavailable.
     */
    @ExceptionHandler(ServiceUnavailableException.class)
    public ResponseEntity<ErrorResponse> handleServiceUnavailable(
            ServiceUnavailableException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
    }

    /**
     * Maneja errores internos lanzados explícitamente.
     * HTTP 500 - Internal Server Error.
     */
    @ExceptionHandler(InternalServerException.class)
    public ResponseEntity<ErrorResponse> handleInternalServer(
            InternalServerException exception) {
        return buildResponse(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Maneja errores de validación de los campos recibidos.
     * HTTP 400 - Bad Request.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .filter(Objects::nonNull)
                .findFirst()
                .orElse("Validation error");

        return buildResponse(message, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja cualquier excepción no contemplada específicamente.
     * HTTP 500 - Internal Server Error.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception exception) {
        return buildResponse(
                "Ha ocurrido un error interno en el servidor",
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    /**
     * Construye la respuesta de error utilizando ErrorResponseFactory.
     */
    private ResponseEntity<ErrorResponse> buildResponse(
            String message,
            HttpStatus status) {

        ErrorResponse response = errorResponseFactory.create(message, status);

        return ResponseEntity.status(status).body(response);
    }
}
