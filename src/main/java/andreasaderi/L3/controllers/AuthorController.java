package andreasaderi.L3.controllers;

import andreasaderi.L3.entities.Author;
import andreasaderi.L3.payloads.AuthorPayload;
import andreasaderi.L3.services.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;


    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public List<Author> findAll() {
        return authorService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author createAuthor(@RequestBody AuthorPayload body) {
        return authorService.createAuthor(body);
    }

    @GetMapping("/{id}")
    public Author findById(@PathVariable long id) {
        return authorService.findById(id);
    }

    @PutMapping("/{id}")
    public Author findByIdAndUpdate(@PathVariable long id, @RequestBody AuthorPayload body) {
        return authorService.findByIdAndUpdate(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable long id) {
        authorService.deleteById(id);
    }

}
