package vod.data;

import org.springframework.data.repository.CrudRepository;
import vod.model.Book;
import java.util.List;

public interface BookRepository extends CrudRepository<Book, Integer> {
    List<Book> findByNameContaining(String name);
}