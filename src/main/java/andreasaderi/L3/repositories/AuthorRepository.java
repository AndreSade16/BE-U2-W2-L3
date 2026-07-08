package andreasaderi.L3.repositories;

import andreasaderi.L3.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AuthorRepository extends JpaRepository<Author, UUID> {
    boolean existsByEmail(String email);
}
