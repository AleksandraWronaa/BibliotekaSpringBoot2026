package vod.web.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import vod.model.Book;
import vod.model.Library;
import vod.service.BookService;
import vod.service.LibraryService;

import java.net.URI;
import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/webapi")
public class BookRest {

    private static final Logger log = Logger.getLogger(BookRest.class.getName());

    private final BookService bookService;
    private final LibraryService libraryService;

    public BookRest(BookService bookService, LibraryService libraryService) {
        this.bookService = bookService;
        this.libraryService = libraryService;
    }

    @GetMapping("/books")
    public List<Book> getBooks() {
        log.info("REST: Request to get all books");
        return bookService.getAllBooks();
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> getBook(@PathVariable("id") int id) {
        Book book = bookService.getBookById(id);
        if (book != null) {
            return ResponseEntity.ok(book);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/libraries/{libraryId}/books")
    public ResponseEntity<List<Book>> getBooksInLibrary(@PathVariable("libraryId") int libraryId) {
        Library library = libraryService.getLibraryById(libraryId);
        if (library == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(bookService.getBooksInLibrary(library));
    }

    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody BookDTO bookDTO) {
        log.info("REST: About to add new book from DTO: " + bookDTO.getTitle());

        Book book = new Book();
        book.setTitle(bookDTO.getTitle());
        book.setRating(bookDTO.getRating());
        book.setAuthor(bookService.getAuthorById(bookDTO.getAuthorId()));

        Book savedBook = bookService.addBook(book);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedBook.getId())
                .toUri();

        return ResponseEntity.created(location).body(savedBook);

    }
}