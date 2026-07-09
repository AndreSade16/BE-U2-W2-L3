package andreasaderi.L3.payloads;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@ToString
public class AuthorPayload {
    @NotNull(message = "Name field must be filled.")
    @Size(min = 3, message = "Name must be at least 3 characters long")
    @NotBlank(message = "Name can't be empty or blank")
    private String name;
    @NotNull(message = "Surname field must be filled.")
    @Size(min = 3, message = "Surname must be at least 3 characters long")
    @NotBlank(message = "Name can't be empty or blank")
    private String surname;
    @NotNull(message = "Email field must be filled")
    @Email
    private String email;
    @NotNull(message = "Date of birth field must be filled.")
    @Past(message = "Date of birth must be set in the past.")
    private LocalDate dateOfBirth;

    public AuthorPayload(String name, String surname, String email, LocalDate dateOfBirth) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
    }
}
