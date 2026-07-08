package andreasaderi.L3.controllers;

import andreasaderi.L3.entities.Author;
import andreasaderi.L3.payloads.AuthorPayload;
import andreasaderi.L3.payloads.CreateAuthorPayload;
import andreasaderi.L3.services.AuthorService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;


    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public Page<Author> findAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return authorService.findAll(page, size);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateAuthorPayload createAuthor(@RequestBody AuthorPayload body) {
        Author saved = authorService.createAuthor(body);
        return new CreateAuthorPayload(saved.getId());
    }

    @GetMapping("/{id}")
    public Author findById(@PathVariable UUID id) {
        return authorService.findById(id);
    }

    @PutMapping("/{id}")
    public Author findByIdAndUpdate(@PathVariable UUID id, @RequestBody AuthorPayload body) {
        return authorService.findByIdAndUpdate(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id) {
        authorService.deleteById(id);
    }

}
