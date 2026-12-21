package io.github.rld.insectspecimenmanager.domain.model;

/**
 * 地理座標を表す不変なクラス
 *
 * @param latitude  緯度（十進度，-90度以上90度以下）
 * @param longitude 経度（十進度，-180度以上180度以下）
 */
public record GeoCoordinate(
	double latitude,	// 緯度
	double longitude	// 経度
) {

	/**
	 * 緯度と経度の有効範囲を検証して地理座標を生成
	 *
	 * @param  latitude 	緯度（十進度）
	 * @param  longitude 	経度（十進度）
	 * @throws IllegalArgumentException
	 * 						緯度または経度が範囲外，
	 * 						非数，または無限大の場合
	 */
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
