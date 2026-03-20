package vod.web.rest;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import vod.model.Library;
import vod.service.LibraryService;

@Component
public class LibraryValidator implements Validator {

    private final LibraryService libraryService;

    public LibraryValidator(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return clazz.isAssignableFrom(Library.class);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Library validatedLibrary = (Library) target;

        boolean duplicated = libraryService.getAllLibraries().stream()
                .anyMatch(library -> library.getName().equalsIgnoreCase(validatedLibrary.getName()));

        if (duplicated) {
            errors.rejectValue("name", "library.name.duplicated");
        }
    }
}