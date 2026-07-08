package andreasaderi.L3.services;

import andreasaderi.L3.entities.Author;
import andreasaderi.L3.entities.Blog;
import andreasaderi.L3.payloads.BlogPayload;
import andreasaderi.L3.repositories.BlogRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class BlogService {
    private final AuthorService authorService;
    private final BlogRepository blogRepository;

    public BlogService(AuthorService authorService, BlogRepository blogRepository) {
        this.authorService = authorService;
        this.blogRepository = blogRepository;
    }

    public Page<Blog> findAll(int page, int size) {
        if (page < 0) page = 0;
        if (size > 50) size = 20;
        if (size < 0) size = 10;
        Pageable pageable = PageRequest.of(page, size);

        return blogRepository.findAll(pageable);
    }

    public Blog saveBlog(BlogPayload blogPayload) {
        Author author = authorService.findById(blogPayload.getAuthorId());
        Blog newBlog = new Blog(blogPayload.getCategory(), blogPayload.getTitle(), blogPayload.getContent(), blogPayload.getDurationMins(), author);
        Blog saved = blogRepository.save(newBlog);
        System.out.println("Blog " + newBlog.getId() + " has been created.");
        return saved;
    }

    public Blog findById(long id) {
        Blog found = null;

        return found;
    }

    public Blog findByIdAndUpdate(long id, BlogPayload body) {
        Blog found = findById(id);
        found.setCategory(body.getCategory());
        found.setTitle(body.getTitle());
        found.setContent(body.getContent());
        found.setDurationMins(body.getDurationMins());
        return found;
    }

    public void deleteById(long id) {
        Blog found = findById(id);

    }

}
