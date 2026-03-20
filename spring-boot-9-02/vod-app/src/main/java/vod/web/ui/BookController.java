package vod.web.ui;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import vod.model.Author;
import vod.model.Library;
import vod.service.BookService;
import vod.service.LibraryService;

@Controller
public class BookController {

    private final BookService bookService;
    private final LibraryService libraryService;

    public BookController(BookService bookService, LibraryService libraryService) {
        this.bookService = bookService;
        this.libraryService = libraryService;
    }

    @GetMapping("/books")
    public String getBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "booksView";
    }

    @GetMapping("/libraries-view/{libraryId}/books")
    public String getBooksInLibrary(@PathVariable("libraryId") int libraryId, Model model) {
        Library library = libraryService.getLibraryById(libraryId);
        model.addAttribute("books", bookService.getBooksInLibrary(library));
        return "booksView";
    }

    @GetMapping("/authors-view/{authorId}/books")
    public String getBooksByAuthor(@PathVariable("authorId") int authorId, Model model) {
        Author author = bookService.getAuthorById(authorId);
        model.addAttribute("books", bookService.getBooksByAuthor(author));
        return "booksView";
    }
}