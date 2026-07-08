package andreasaderi.L3.services;

import andreasaderi.L3.entities.Author;
import andreasaderi.L3.exceptions.EmailAlreadyInUseException;
import andreasaderi.L3.exceptions.NotFoundException;
import andreasaderi.L3.payloads.AuthorPayload;
import andreasaderi.L3.repositories.AuthorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public Page<Author> findAll(int page, int size) {
        if (page < 0) page = 0;
        if (size > 50) size = 20;
        if (size < 0) size = 10;
        Pageable pageable = PageRequest.of(page, size);
        return authorRepository.findAll(pageable);
    }

    public Author createAuthor(AuthorPayload body) {
        if (authorRepository.existsByEmail(body.getEmail())) throw new EmailAlreadyInUseException(body.getEmail());
        Author newAuthor = new Author(body.getName(), body.getSurname(), body.getEmail(), body.getDateOfBirth());
        return authorRepository.save(newAuthor);
    }

    public Author findById(UUID id) {
        return authorRepository.findById(id).orElseThrow(() -> new NotFoundException(id));
    }

    public Author findByIdAndUpdate(UUID id, AuthorPayload body) {
        Author found = findById(id);
        found.setName(body.getName());
        found.setSurname(body.getSurname());
        found.setEmail(body.getEmail());
        found.setDateOfBirth(body.getDateOfBirth());
        found.setAvatarUrl("https://ui-avatars.com/api/?name=" + body.getName() + "+" + body.getSurname());
        return found;
    }

    public void deleteById(UUID id) {
        Author found = findById(id);
        authorRepository.deleteById(id);
    }
}
