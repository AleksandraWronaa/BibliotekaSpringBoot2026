package vod.web.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.InitBinder;

import java.util.logging.Logger;

@ControllerAdvice
public class VodAdvice {

    private static final Logger log = Logger.getLogger(VodAdvice.class.getName());
    private final LibraryValidator libraryValidator;

    public VodAdvice(LibraryValidator libraryValidator) {
        this.libraryValidator = libraryValidator;
    }

    @InitBinder("library")
    public void initBinder(WebDataBinder binder) {
        binder.addValidators(libraryValidator);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException e) {
        log.severe("Illegal argument provided: " + e.getMessage());
        return ResponseEntity.status(HttpStatus.I_AM_A_TEAPOT).body(e.getMessage());
    }
}