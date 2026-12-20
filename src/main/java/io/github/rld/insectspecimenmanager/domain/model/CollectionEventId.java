package io.github.rld.insectspecimenmanager.domain.model;

import java.util.UUID;

// 採集イベントを識別するための不変なIDを表すクラス
public record CollectionEventId(UUID value) {

    public CollectionEventId {
        if (value == null) {
            throw new IllegalArgumentException(
                "採集イベントIDは必須です!"
            );
        }
    }
}