package io.github.rld.insectspecimenmanager.domain.model;

import java.time.LocalDate;
import java.util.Optional;

public class CollectionEvent {

    private final CollectionEventId id;
    private final LocalDate collectionDate;
    private final String locality;
    private final String localityDetail;
    private final String collector;
    private final GeoCoordinate coordinate;
    private final Double elevationMeters;
    private final String collectionMethod;

    public CollectionEvent(
        CollectionEventId id,
        LocalDate collectionDate,
        String locality,
        String localityDetail,
        String collector,
        GeoCoordinate coordinate,
        Double elevationMeters,
        String collectionMethod
    ) {

        if (id == null) {
            throw new IllegalArgumentException(
                "採集イベントIDは必須です!"
            );
        }

        validateOptionalText(locality, "採集地");
        validateOptionalText(localityDetail, "採集地詳細");
        validateOptionalText(collector, "採集者");
        validateOptionalText(collectionMethod, "採集方法");

        if (elevationMeters != null
            && !Double.isFinite(elevationMeters)) {
            throw new IllegalArgumentException(
                "標高は有限値で指定してください!"
            );
        }

        this.id = id;
        this.collectionDate = collectionDate;
        this.locality = locality;
        this.localityDetail = localityDetail;
        this.collector = collector;
        this.coordinate = coordinate;
        this.elevationMeters = elevationMeters;
        this.collectionMethod = collectionMethod;
    }

    private static void validateOptionalText(
        String value,
        String fieldName
    ) {
        if (value != null && value.isBlank()) {
            throw new IllegalArgumentException(
                fieldName + "は空にできません!"
            );
        }
    }

    public CollectionEventId getId() {
        return id;
    }

    public Optional<LocalDate> getCollectionDate() {
        return Optional.ofNullable(collectionDate);
    }

    public Optional<String> getLocality() {
        return Optional.ofNullable(locality);
    }

    public Optional<String> getLocalityDetail() {
        return Optional.ofNullable(localityDetail);
    }

    public Optional<String> getCollector() {
        return Optional.ofNullable(collector);
    }

    public Optional<GeoCoordinate> getCoordinate() {
        return Optional.ofNullable(coordinate);
    }

    public Optional<Double> getElevationMeters() {
        return Optional.ofNullable(elevationMeters);
    }

    public Optional<String> getCollectionMethod() {
        return Optional.ofNullable(collectionMethod);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof CollectionEvent other)) {
            return false;
        }

        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
