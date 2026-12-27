package io.github.rld.insectspecimenmanager.domain.model;

import java.time.LocalDate;
import java.util.Optional;

/**
 * 昆虫標本の採集イベントを表すクラス
 *
 * <p>同一の採集機会で得られた複数の標本による共有が可能
 * <p>ID以外の属性は不明な情報を表すnullを許容
 * <p>採集イベントの同一性は{@link CollectionEventId}に基づいて判定
 */
public class CollectionEvent {

	/** 採集イベントを一意に識別するID */
	private final CollectionEventId id;

	/** 採集日  */
	private final LocalDate collectionDate;

	/** 採集地 */
	private final String locality;

	/** 採集地詳細 */
	private final String localityDetail;

	/** 採集者 */
	private final String collector;

	/** 採集地点の地理座標 */
	private final GeoCoordinate coordinate;

	/** 採集地点の標高（メートル） */
	private final Double elevationMeters;

	/** 採集方法 */
	private final String collectionMethod;

	/**
	 * 採集情報を検証して採集イベントを生成
	 *
	 * @param id 				採集イベントID
	 * @param collectionDate	採集日
	 * @param locality			採集地の住所
	 * @param localityDetail	採集地点の詳細情報
	 * @param collector			採集者の氏名
	 * @param coordinate		採集地点の地理座標
	 * @param elevationMeters	採集地点の標高（m）
	 * @param collectionMethod	昆虫の採集方法
	 * @throws IllegalArgumentException
	 * 							IDがnullの場合，
	 *							文字列属性が空文字列または空白のみの場合，
	 *							標高が非数または無限大の場合
	 */
	public CollectionEvent(
		CollectionEventId	id,
		LocalDate			collectionDate,
		String				locality,
		String				localityDetail,
		String				collector,
		GeoCoordinate		coordinate,
		Double				elevationMeters,
		String				collectionMethod
	) {
		if (id == null) {
			throw new IllegalArgumentException(
				"採集イベントIDは必須です!"
			);
		}

		validateOptionalText(locality,			"採集地");
		validateOptionalText(localityDetail,	"採集地詳細");
		validateOptionalText(collector, 		"採集者");
		validateOptionalText(collectionMethod,	"採集方法");

		if (elevationMeters != null
			&& !Double.isFinite(elevationMeters)) {
			throw new IllegalArgumentException(
				"標高は有限値で指定してください!"
			);
		}

		this.id 				= id;
		this.collectionDate		= collectionDate;
		this.locality 			= locality;
		this.localityDetail 	= localityDetail;
		this.collector 			= collector;
		this.coordinate 		= coordinate;
		this.elevationMeters	= elevationMeters;
		this.collectionMethod	= collectionMethod;
	}

	/**
	 * 任意の文字列属性が空文字列または空白のみでないことを検証
	 *
	 * @param  value 	 検証対象の文字列
	 * @param  fieldName エラーメッセージに使用する属性名
	 * @throws IllegalArgumentException
	 * 					 値が空文字列または空白のみの場合
	 */
	private static void validateOptionalText(
		String value,
		String fieldName
	) {
		if (
			value != null &&
			value.isBlank()
		) {
			throw new IllegalArgumentException(
				fieldName + "は空にできません!"
			);
		}
	}

	/**
	 * 採集イベントIDを取得
	 *
	 * @return 採集イベントID
	 */
	public CollectionEventId getId() {
		return id;
	}

	/**
	 * 採集日を取得
	 *
	 * @return 採集日，不明の場合は空のOptional
	 */
	public Optional<LocalDate> getCollectionDate() {
		return Optional.ofNullable(collectionDate);
	}

	/**
	 * 採集地を取得
	 *
	 * @return 採集地，不明の場合は空のOptional
	 */
	public Optional<String> getLocality() {
		return Optional.ofNullable(locality);
	}

	/**
	 * 採集地詳細を取得
	 *
	 * @return 採集地詳細，未設定の場合は空のOptional
	 */
	public Optional<String> getLocalityDetail() {
		return Optional.ofNullable(localityDetail);
	}

	/**
	 * 採集者を取得
	 *
	 * @return 採集者，不明の場合は空のOptional
	 */
	public Optional<String> getCollector() {
		return Optional.ofNullable(collector);
	}

	/**
	 * 地理座標を取得
	 *
	 * @return 地理座標，不明の場合は空のOptional
	 */
	public Optional<GeoCoordinate> getCoordinate() {
		return Optional.ofNullable(coordinate);
	}

	/**
	 * メートル単位の標高を取得
	 *
	 * @return 標高，不明の場合は空のOptional
	 */
	public Optional<Double> getElevationMeters() {
		return Optional.ofNullable(elevationMeters);
	}

	/**
	 * 採集方法を取得
	 *
	 * @return 採集方法，不明の場合は空のOptional
	 */
	public Optional<String> getCollectionMethod() {
		return Optional.ofNullable(collectionMethod);
	}

	/**
	 * 採集イベントIDに基づいて同一性を判定
	 *
	 * @param obj 比較対象のオブジェクト
	 * @return	  同じ採集イベントIDを持つ場合はtrue，それ以外はfalse
	 */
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

	/**
	 * 採集イベントIDに基づいてハッシュ値を算出
	 *
	 * @return 採集イベントのハッシュ値
	 */
	@Override
	public int hashCode() {
		return id.hashCode();
	}
}
