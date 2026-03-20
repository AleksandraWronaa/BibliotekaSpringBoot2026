package vod.data;

import org.springframework.data.repository.CrudRepository;
import vod.model.Library;
import java.util.List;

public interface LibraryRepository extends CrudRepository<Library, Integer> {
    List<Library> findByNameContaining(String name);
}