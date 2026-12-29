package io.github.rld.insectspecimenmanager.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// 地理座標の生成条件と同値性を検証するクラス
class GeoCoordinateTest {

	//#region Positive Test Methods
	// 境界値を含む有効な座標によって地理座標を生成できることを検証
	@ParameterizedTest
	@CsvSource({
		"35.2, 139.25",
		"0.0, 0.0",
		"-90.0, -180.0",
		"90.0, 180.0"
	})
	void acceptsValidCoordinates(
		double latitude,
		double longitude
	) {
		GeoCoordinate coordinate = new GeoCoordinate(latitude, longitude);

		assertEquals(latitude, coordinate.latitude());
		assertEquals(longitude, coordinate.longitude());
	}
	//#endregion

	//#region Negative Test Methods
	// 無効な緯度が拒否されることを検証
	@ParameterizedTest
	@ValueSource(doubles = {
		-90.0001,
		90.0001,
		Double.NaN,
		Double.NEGATIVE_INFINITY,
		Double.POSITIVE_INFINITY
	})
	void rejectsInvalidLatitude(double latitude) {
		assertThrows(
			IllegalArgumentException.class,
			() -> new GeoCoordinate(latitude, 0.0)
		);
	}

	// 無効な経度が拒否されることを検証
	@ParameterizedTest
	@ValueSource(doubles = {
		-180.0001,
		180.0001,
		Double.NaN,
		Double.NEGATIVE_INFINITY,
		Double.POSITIVE_INFINITY
	})
	void rejectsInvalidLongitude(double longitude) {
		assertThrows(
			IllegalArgumentException.class,
			() -> new GeoCoordinate(0.0, longitude)
		);
	}
	//#endregion

	//#region Equality Methods
	// 同じ緯度と経度を持つ地理座標が等しいことを検証
	@Test
	void sameValuesAreEqual() {
		GeoCoordinate first = new GeoCoordinate(35.2, 139.25);
		GeoCoordinate second = new GeoCoordinate(35.2, 139.25);

		assertEquals(first, second);
		assertEquals(first.hashCode(), second.hashCode());
	}

	// 緯度または経度が異なる地理座標が等しくないことを検証
	@Test
	void differentValuesAreNotEqual() {
		GeoCoordinate coordinate = new GeoCoordinate(35.2, 139.25);

		assertNotEquals(
			coordinate,
			new GeoCoordinate(35.3, 139.25)
		);

		assertNotEquals(
			coordinate,
			new GeoCoordinate(35.2, 139.35)
		);
	}
	//#endregion
}