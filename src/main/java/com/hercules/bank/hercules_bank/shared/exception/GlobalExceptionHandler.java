package com.hercules.bank.hercules_bank.shared.exception;

import com.hercules.bank.hercules_bank.transaction.exception.AccountNotActiveException;
import com.hercules.bank.hercules_bank.transaction.exception.InsufficientFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.hercules.bank.hercules_bank.account.exception.AccountNotFoundException;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccountNotFoundException.class)
    public ProblemDetail handleAccountNotFoundException(AccountNotFoundException e) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND, e.getMessage());
        pd.setTitle("Cuenta no encontrada");
        return pd;
    }

    @ExceptionHandler(InsufficientFoundException.class)
    public ProblemDetail handleInsufficientFoundException(InsufficientFoundException e) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                HttpStatusCode.valueOf(422), e.getMessage());
        pd.setTitle("Saldo insuficiente");
        return pd;
    }

    @ExceptionHandler(AccountNotActiveException.class)
    public ProblemDetail handleAccountNotActiveException(AccountNotActiveException e) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                HttpStatusCode.valueOf(422), e.getMessage());
        pd.setTitle("Cuenta no activada");
        return pd;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException e) {
        ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        pd.setTitle("Error al validar");

        List<String> errors = new ArrayList<>();

        e.getBindingResult().getFieldErrors()
                .forEach(err -> errors.add(err.getField() + ":" +  err.getDefaultMessage()));

        e.getBindingResult().getGlobalErrors()
                .forEach(error -> {errors.add(error.getDefaultMessage());});

        pd.setProperty("errors", errors);

        return pd;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGeneral(Exception e) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR, "Error al processar los datos");
        pd.setTitle("Error interno");
        return pd;
    }
}
