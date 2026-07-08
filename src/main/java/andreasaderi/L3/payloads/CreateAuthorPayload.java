package andreasaderi.L3.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.UUID;

@AllArgsConstructor
@Getter
public class CreateAuthorPayload {
    private UUID id;
}
