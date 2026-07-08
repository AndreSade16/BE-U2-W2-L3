package andreasaderi.L3.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@ToString
public class BlogPayload {
    private String category;
    private String title;
    private String content;
    private int durationMins;
}
