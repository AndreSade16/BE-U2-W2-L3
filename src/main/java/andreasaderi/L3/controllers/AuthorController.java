package andreasaderi.L3.controllers;

import andreasaderi.L3.entities.Author;
import andreasaderi.L3.exceptions.ValidationException;
import andreasaderi.L3.payloads.AuthorPayload;
import andreasaderi.L3.payloads.CreateAuthorPayload;
import andreasaderi.L3.services.AuthorService;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
    public CreateAuthorPayload createAuthor(@RequestBody @Validated AuthorPayload body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {

            throw new ValidationException(validationResult.getFieldErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).toList());
        }
        Author saved = authorService.createAuthor(body);
        return new CreateAuthorPayload(saved.getId());
    }

    @GetMapping("/{id}")
    public Author findById(@PathVariable UUID id) {
        return authorService.findById(id);
    }

    @PutMapping("/{id}")
    public Author findByIdAndUpdate(@PathVariable UUID id, @RequestBody @Validated AuthorPayload body, BindingResult validationResult) {
        if (validationResult.hasErrors()) {
            throw new ValidationException(validationResult.getFieldErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).toList());
        }
        return authorService.findByIdAndUpdate(id, body);
    }

    @PatchMapping("/{id}/avatar")
    public void updateAvatar(@PathVariable UUID id, @RequestParam("profile_picture") MultipartFile file) {
        authorService.updateAvatar(id, file);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id) {
        authorService.deleteById(id);
    }

}
