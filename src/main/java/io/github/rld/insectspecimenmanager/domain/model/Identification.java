package io.github.rld.insectspecimenmanager.domain.model;

import static io.github.rld.insectspecimenmanager.domain.model.DomainNormalization.normalizeText;
import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateOptionalText;
import static io.github.rld.insectspecimenmanager.domain.model.DomainValidation.validateRequired;

import java.time.LocalDate;
import java.util.Optional;

/**
 * 昆虫標本の同定情報を表すクラス
 */
public final class Identification {

	//#region Fields
	private final IdentificationId id;
	private final SpecimenId specimenId;
	private final TaxonId taxonId;
	private final String identifiedBy;
	private final LocalDate identificationDate;
	private final String qualifier;
	private final String notes;
	private final boolean current;
	//#endregion

	//#region Constructor
	/**
	 * 同定情報を検証して生成
	 *
	 * @param  id 同定情報を一意に識別するID
	 * @param  specimenId 同定対象の標本ID
	 * @param  taxonId 同定された分類群ID
	 * @param  identifiedBy	同定者
	 * @param  identificationDate 同定日
	 * @param  qualifier 同定限定詞
	 * @param  notes 同定に関する備考
	 * @param  current 現在有効な同定であるかを表すフラグ
	 *
	 * @throws IllegalArgumentException
	 * 			必須属性がnullの場合,
	 *			文字列属性が空文字列または空白のみの場合
	 */
	public Identification(
		IdentificationId id,
		SpecimenId specimenId,
		TaxonId taxonId,
		String identifiedBy,
		LocalDate identificationDate,
		String qualifier,
		String notes,
		boolean current
	) {
		// Validation
		validateRequired(id, "同定情報ID");
		validateRequired(specimenId, "標本ID");
		validateRequired(taxonId, "分類群ID");

		validateOptionalText(identifiedBy, "同定者");
		validateOptionalText(qualifier, "同定限定詞");
		validateOptionalText(notes, "同定に関する備考");


		this.id = id;
		this.specimenId = specimenId;
		this.taxonId = taxonId;
		this.identifiedBy = normalizeText(identifiedBy);
		this.identificationDate = identificationDate;
		this.qualifier = normalizeText(qualifier);
		this.notes = normalizeText(notes);
		this.current = current;
	}
	//#endregion

	//#region Getters
	public IdentificationId getId() { return id; }
	public SpecimenId getSpecimenId() { return specimenId; }
	public TaxonId getTaxonId() { return taxonId; }
	public boolean isCurrent() { return current; }

	/**
	 * 同定者を取得
	 *
	 * @return 同定者，不明の場合は空のOptional
	 */
	public Optional<String> getIdentifiedBy() {
		return Optional.ofNullable(identifiedBy);
	}

	/**
	 * 同定日を取得
	 *
	 * @return 同定日，不明の場合は空のOptional
	 */
	public Optional<LocalDate> getIdentificationDate() {
		return Optional.ofNullable(identificationDate);
	}

	/**
	 * 同定限定詞を取得
	 *
	 * @return 同定限定詞，空の場合は空のOptional
	 */
	public Optional<String> getQualifier() {
		return Optional.ofNullable(qualifier);
	}

	/**
	 * 同定に関する備考を取得
	 *
	 * @return 同定に関する備考，空の場合は空のOptional
	 */
	public Optional<String> getNotes() {
		return Optional.ofNullable(notes);
	}
	//#endregion

	//#region Object Methods
	/**
	 * 同定情報IDに基づいて同一性を判定
	 *
	 * @param obj 比較対象のオブジェクト
	 * @return	  同じ同定情報IDを持つ場合はtrue，それ以外はfalse
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}

		if (!(obj instanceof Identification other)) {
			return false;
		}

		return id.equals(other.id);
	}

	/**
	 * 同定情報IDに基づいてハッシュ値を算出
	 *
	 * @return 同定情報のハッシュ値
	 */
	@Override
	public int hashCode() {
		return id.hashCode();
	}
	//#endregion
}

