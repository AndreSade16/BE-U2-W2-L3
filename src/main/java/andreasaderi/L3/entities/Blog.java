package andreasaderi.L3.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.UUID;

@Getter
@Setter
@ToString
@Entity
@Table(name = "blogs")
public class Blog {
    @Id
    @GeneratedValue
    private UUID id;
    @Column(nullable = false)
    private String category;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false, name = "cover_url")
    private String coverUrl;
    @Column(nullable = false)
    private String content;
    @Column(nullable = false, name = "duration_mins")
    private int durationMins;

    public Blog(String category, String title, String content, int durationMins) {
        this.category = category;
        this.title = title;
        this.coverUrl = "https://piscsum.photos/200/300";
        this.content = content;
        this.durationMins = durationMins;
    }
}
