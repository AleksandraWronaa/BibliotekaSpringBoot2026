package vod.web.rest;

import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vod.model.Library;
import vod.model.Book;
import vod.service.LibraryService;
import vod.service.BookService;

import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;

@RestController
@RequestMapping("/webapi")
public class LibraryRest {

    private static final Logger log = Logger.getLogger(LibraryRest.class.getName());

    private final LibraryService libraryService;
    private final BookService bookService;
    private final MessageSource messageSource;

    public LibraryRest(LibraryService libraryService, BookService bookService, MessageSource messageSource) {
        this.libraryService = libraryService;
        this.bookService = bookService;
        this.messageSource = messageSource;
    }

    @GetMapping("/libraries")
    public ResponseEntity<List<Library>> getLibraries(@RequestParam(required = false) Integer bookId) {
        if (bookId != null) {
            Book book = bookService.getBookById(bookId);
            if (book == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(libraryService.getLibrariesByBook(book));
        }
        return ResponseEntity.ok(libraryService.getAllLibraries());
    }

    @GetMapping("/libraries/{id}")
    public ResponseEntity<Library> getLibrary(@PathVariable("id") int id) {
        Library library = libraryService.getLibraryById(id);
        if (library == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(library);
    }

    @PostMapping("/libraries")
    public ResponseEntity<?> addLibrary(
            @Validated @RequestBody Library library,
            Errors errors,
            @RequestHeader(name = "Accept-Language", required = false) Locale locale) {

        log.info("REST: About to add new library: " + library.getName());

        if (errors.hasErrors()) {
            String errorMessage = errors.getAllErrors().stream()
                    .map(oe -> messageSource.getMessage(oe.getCode(), null, locale))
                    .reduce("errors:\n", (accu, message) -> accu + message + "\n");

            return ResponseEntity.badRequest().body(errorMessage);
        }

        Library savedLibrary = libraryService.addLibrary(library);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedLibrary);
    }
}