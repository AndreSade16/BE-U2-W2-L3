package andreasaderi.L3.controllers;

import andreasaderi.L3.entities.Blog;
import andreasaderi.L3.payloads.BlogPayload;
import andreasaderi.L3.payloads.CreatedBlogPayload;
import andreasaderi.L3.services.BlogService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/blogs")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @GetMapping
    public Page<Blog> findAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return blogService.findAll(page, size);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedBlogPayload createBlog(@RequestBody BlogPayload body) {
        Blog saved = blogService.saveBlog(body);

        return new CreatedBlogPayload(saved.getId());
    }

    @GetMapping("/{id}")
    public Blog findById(@PathVariable UUID id) {
        return blogService.findById(id);
    }

    @PutMapping("/{id}")
    public Blog findByIdAndUpdate(@PathVariable UUID id, @RequestBody BlogPayload body) {
        return blogService.findByIdAndUpdate(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id) {
        blogService.deleteById(id);
    }
}
