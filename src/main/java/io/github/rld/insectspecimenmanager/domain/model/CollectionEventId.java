package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

public record CollectionEventId(UUID value) {

    public CollectionEventId {
        if (value == null) {
            throw new IllegalArgumentException(
                "採集イベントIDは必須です!"
            );
        }
    }
}
