package io.github.rld.insectspecimenmanager.domain.model;

// 昆虫標本を識別するための不変なIDを表すクラス
public record SpecimenId(String value) {

    public SpecimenId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                "標本IDは空にできません!"
            );
        }
    }
}