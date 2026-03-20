package vod.data;

import org.springframework.data.repository.CrudRepository;
import vod.model.Author;
import java.util.List;

public interface AuthorRepository extends CrudRepository<Author, Integer> {
    List<Author> findByNameContaining(String name);
}