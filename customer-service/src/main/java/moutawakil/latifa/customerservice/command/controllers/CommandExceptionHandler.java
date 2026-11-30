package moutawakil.latifa.customerservice.command.controllers;

import org.axonframework.commandhandling.CommandExecutionException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(basePackageClasses = CommandExceptionHandler.class)
public class CommandExceptionHandler {

    @ExceptionHandler(CommandExecutionException.class)
    public ProblemDetail onRejectedCommand(CommandExecutionException exception) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, exception.getMessage());
    }
}
