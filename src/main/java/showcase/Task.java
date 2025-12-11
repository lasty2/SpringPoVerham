package showcase;

import java.util.UUID;

public record Task(UUID id, String title, boolean isFinished) {

    public Task(String details) {
        this(UUID.randomUUID(), details, false);
    }
}
