package vod.service.impl;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;
import vod.model.Library;
import vod.model.Book;
import vod.repository.LibraryDao;
import vod.repository.BookDao;
import vod.service.LibraryService;

import java.util.List;
import java.util.logging.Logger;

@Service
@Scope("prototype")
public class LibraryServiceBean implements LibraryService {

    private static final Logger log = Logger.getLogger(LibraryServiceBean.class.getName());
    private final LibraryDao libraryDao;
    private final BookDao bookDao;

    public LibraryServiceBean(LibraryDao libraryDao, BookDao bookDao) {
        this.libraryDao = libraryDao;
        this.bookDao = bookDao;
    }

    @Override
    public List<Library> getAllLibraries() {
        log.info("Request to get all libraries");
        return libraryDao.findAll();
    }

    @Override
    public Library getLibraryById(int id) {
        return libraryDao.findById(id);
    }

    @Override
    public List<Library> getLibrariesByBook(Book b) {
        return libraryDao.findByBook(b);
    }

    @Override
    public List<Book> getBooksInLibrary(Library l) {
        return bookDao.findByLibrary(l);
    }

    @Override
    public Library addLibrary(Library l) {
        log.info("Service: adding new library " + l.getName());
        return libraryDao.add(l);
    }
}