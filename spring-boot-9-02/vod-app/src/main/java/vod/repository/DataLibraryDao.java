package vod.repository;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
import vod.data.LibraryRepository;
import vod.model.Book;
import vod.model.Library;

import java.util.List;

@Repository
@Primary
public class DataLibraryDao implements LibraryDao {

    private final LibraryRepository repository;

    public DataLibraryDao(LibraryRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Library> findAll() {
        return (List<Library>) repository.findAll();
    }

    @Override
    public Library findById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public List<Library> findByBook(Book b) {
       return null;
    }

    @Override
    public Library add(Library l) {
        return repository.save(l);
    }
}