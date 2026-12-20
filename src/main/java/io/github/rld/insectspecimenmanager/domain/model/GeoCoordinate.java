package io.github.rld.insectspecimenmanager.domain.model;

// 地理座標を表す不変なクラス
public record GeoCoordinate(
    double latitude,
    double longitude
) {

    public GeoCoordinate {
        if (
            !Double.isFinite(latitude)
            || latitude < -90.0
            || latitude > 90.0
        ) {
            throw new IllegalArgumentException(
                "緯度は-90から90の範囲で指定してください!"
            );
        }

        if (
            !Double.isFinite(longitude)
            || longitude < -180.0
            || longitude > 180.0
        ) {
            throw new IllegalArgumentException(
                "経度は-180から180の範囲で指定してください!"
            );
        }
    }
}
