package andreasaderi.L3.services;

import andreasaderi.L3.entities.Author;
import andreasaderi.L3.exceptions.EmailAlreadyInUseException;
import andreasaderi.L3.exceptions.FileNotAllowedException;
import andreasaderi.L3.exceptions.NotFoundException;
import andreasaderi.L3.payloads.AuthorPayload;
import andreasaderi.L3.repositories.AuthorRepository;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final Cloudinary fileUploader;

    public AuthorService(AuthorRepository authorRepository, Cloudinary fileUploader) {
        this.fileUploader = fileUploader;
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

    public void updateAvatar(UUID id, MultipartFile file) {
        if (file.getSize() >= 10485760) throw new FileNotAllowedException("File size can't be more than 10MB");
        if (!(Objects.equals(file.getContentType(), "image/jpeg") || Objects.equals(file.getContentType(), "image/gif") || Objects.equals(file.getContentType(), "image/png") || Objects.equals(file.getContentType(), "image/webp")))
            throw new FileNotAllowedException("File must be an img");

        Author author = findById(id);

        try {
            Map result = fileUploader.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            String url = (String) result.get("secure_url");
            author.setAvatarUrl(url);
            authorRepository.save(author);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
