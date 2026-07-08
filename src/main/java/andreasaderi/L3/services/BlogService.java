package andreasaderi.L3.services;

import andreasaderi.L3.NotFoundException;
import andreasaderi.L3.entities.Blog;
import andreasaderi.L3.payloads.BlogPayload;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlogService {
    private List<Blog> blogsDB = new ArrayList<>();

    public List<Blog> findAll() {
        return blogsDB;
    }

    public Blog saveBlog(BlogPayload blogPayload) {
        Blog newBlog = new Blog(blogPayload.getCategory(), blogPayload.getTitle(), blogPayload.getContent(), blogPayload.getDurationMins());
        blogsDB.add(newBlog);
        System.out.println("Blog " + newBlog.getId() + " has been created.");
        return newBlog;
    }

    public Blog findById(long id) {
        Blog found = null;

        for (Blog blog : blogsDB) {
            if (blog.getId() == id) {
                found = blog;
            }
        }
        if (found == null) throw new NotFoundException(id);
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

        if (found != null) {
            blogsDB.remove(found);
        }
    }

}
