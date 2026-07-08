package andreasaderi.L3.services;

import andreasaderi.L3.NotFoundException;
import andreasaderi.L3.entities.Author;
import andreasaderi.L3.payloads.AuthorPayload;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorService {
    List<Author> authorDb = new ArrayList<>();

    public List<Author> findAll() {
        return authorDb;
    }

    public Author createAuthor(AuthorPayload body) {
        Author newAuthor = new Author(body.getName(), body.getSurname(), body.getEmail(), body.getDateOfBirth());
        authorDb.add(newAuthor);
        return newAuthor;
    }

    public Author findById(long id) {
        Author found = null;
        for (Author a : authorDb) {
            if (a.getId() == id) {
                found = a;
            }
        }

        if (found == null) throw new NotFoundException(id);

        return found;
    }

    public Author findByIdAndUpdate(long id, AuthorPayload body) {
        Author found = findById(id);
        found.setName(body.getName());
        found.setSurname(body.getSurname());
        found.setEmail(body.getEmail());
        found.setDateOfBirth(body.getDateOfBirth());
        found.setAvatarUrl("https://ui-avatars.com/api/?name=" + body.getName() + "+" + body.getSurname());
        return found;
    }

    public void deleteById(long id) {
        Author found = findById(id);

        if (found != null) {
            authorDb.remove(found);
        }
    }
}
