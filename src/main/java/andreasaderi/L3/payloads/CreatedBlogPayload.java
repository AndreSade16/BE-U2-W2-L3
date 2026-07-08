package andreasaderi.L3.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class CreatedBlogPayload {
    private UUID id;
}
