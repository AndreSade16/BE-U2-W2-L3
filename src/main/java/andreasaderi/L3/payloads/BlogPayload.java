package andreasaderi.L3.payloads;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.UUID;

@AllArgsConstructor
@Getter
@ToString
public class BlogPayload {
    @NotNull(message = "Category field must be filled in.")
    @NotBlank(message = "Category field can't be empty or blank.")
    @Size(min = 3, message = "Category must be at least 3 characters long.")
    private String category;
    @NotNull(message = "Title field must be filled in.")
    @NotBlank(message = "Title field can't be empty or blank.")
    @Size(min = 3, message = "Title must be at least 3 characters long.")
    private String title;
    @NotNull(message = "Content field must be filled in.")
    @NotBlank(message = "Content field can't be empty or blank.")
    @Size(min = 10, message = "Content must be at least 10 characters long.")
    private String content;
    @Positive(message = "Duration must be positive.")
    @NotNull(message = "Duration field must be filled in.")
    private int durationMins;
    //    @NotNull(message = "Author id field must be filled in")
//    @NotBlank(message = "Author id can't be empty or blank")
    private UUID authorId;
}
