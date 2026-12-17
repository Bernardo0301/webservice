package com.educandoweb.webservice.handler;

import com.educandoweb.webservice.exception.BadRequestException;
import com.educandoweb.webservice.exception.ConflictException;
import com.educandoweb.webservice.exception.NotFoundException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Object> handleNotFoundException(NotFoundException ex) {
        return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<Object> handleConflictException(ConflictException ex) {
        return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Object> handleBadRequestException(BadRequestException ex) {
        return buildErrorResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleDataIntegrityViolationException(DataIntegrityViolationException ex) {
        String mensagem = "Erro de integridade no banco de dados.";
        
        if (ex.getCause() != null && ex.getCause().getMessage() != null) {
            String causeMessage = ex.getCause().getMessage().toLowerCase();
            
            if (causeMessage.contains("value too long") || causeMessage.contains("value exceeds") || causeMessage.contains("length")) {
                mensagem = "Um dos campos ultrapassou o limite máximo de caracteres permitido.";
            } else if (causeMessage.contains("fk_") || causeMessage.contains("foreign key") || causeMessage.contains("violates foreign key")) {
                mensagem = "Não é possível realizar a operação, pois o registro possui vinculações ativas no sistema.";
            } else if (causeMessage.contains("unique") || causeMessage.contains("duplicate key")) {
                mensagem = "Já existe um registro cadastrado com estas informações únicas.";
            }
        }

        return buildErrorResponse(HttpStatus.CONFLICT, mensagem);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Object> handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        String mensagem = "Corpo da requisição inválido ou mal formatado.";
        return buildErrorResponse(HttpStatus.BAD_REQUEST, mensagem);
    }

    @ExceptionHandler(org.springframework.beans.TypeMismatchException.class)
    public ResponseEntity<Object> handleTypeMismatchException(org.springframework.beans.TypeMismatchException ex) {
        String mensagem = "Valor informado é inválido.";
        return buildErrorResponse(HttpStatus.BAD_REQUEST, mensagem);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationException(MethodArgumentNotValidException ex) {
        String mensagemErro = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> {
                    if (error.getCode() != null && error.getCode().contains("typeMismatch")) {
                        return "O campo '" + error.getField() + "' recebeu um valor com formato ou tipo inválido.";
                    }
                    return error.getDefaultMessage();
                })
                .findFirst()
                .orElse("Erro de validação nos campos informados.");

        return buildErrorResponse(HttpStatus.BAD_REQUEST, mensagemErro);
    }

    @ExceptionHandler(org.springframework.validation.BindException.class)
    public ResponseEntity<Object> handleBindException(org.springframework.validation.BindException ex) {
        String mensagemErro = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> "O campo recebeu um valor com formato ou tipo inválido.")
                .findFirst()
                .orElse("Erro de formatação nos parâmetros enviados.");
        return buildErrorResponse(HttpStatus.BAD_REQUEST, mensagemErro);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex) {
        return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Ocorreu um imprevisto no sistema.");
    }

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    
    private ResponseEntity<Object> buildErrorResponse(HttpStatus status, String message) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now().format(FORMATTER));
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);

        return new ResponseEntity<>(body, status);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
        public ResponseEntity<Object> handlerMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex){
            return buildErrorResponse(HttpStatus.BAD_REQUEST, "Um parâmetro recebeu um valor inválido");
    }

}