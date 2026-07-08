package andreasaderi.L3.payloads;

import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@ToString
public class AuthorPayload {
    private String name;
    private String surname;
    private String email;
    private LocalDate dateOfBirth;

    public AuthorPayload(String name, String surname, String email, LocalDate dateOfBirth) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.dateOfBirth = dateOfBirth;
    }
}
