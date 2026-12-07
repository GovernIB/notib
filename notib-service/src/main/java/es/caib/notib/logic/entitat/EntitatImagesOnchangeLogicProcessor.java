package es.caib.notib.logic.entitat;

import es.caib.notib.logic.base.service.BaseReadonlyResourceService;
import es.caib.notib.logic.intf.base.exception.AnswerRequiredException;
import es.caib.notib.logic.intf.base.model.FileReference;
import es.caib.notib.logic.intf.model.EntitatResource;

import java.io.Serializable;
import java.util.Map;

public class EntitatImagesOnchangeLogicProcessor implements BaseReadonlyResourceService.OnChangeLogicProcessor<EntitatResource> {

	@Override
	public void onChange(Serializable id, EntitatResource previous, String fieldName, Object fieldValue,
						 Map<String, AnswerRequiredException.AnswerValue> answers, String[] previousFieldNames, EntitatResource target) {

		if (EntitatResource.Fields.logoImgFile.equals(fieldName)) {
			if (fieldValue != null) {
				target.setLogoImgBytes(((FileReference)fieldValue).getContent());
			} else {
				target.setLogoImgBytes(null);
			}
		} else if (EntitatResource.Fields.faviconImgFile.equals(fieldName)) {
			if (fieldValue != null) {
				target.setFaviconImgBytes(((FileReference)fieldValue).getContent());
			} else {
				target.setFaviconImgBytes(null);
			}
		} else if (EntitatResource.Fields.menuImgFile.equals(fieldName)) {
			if (fieldValue != null) {
				target.setMenuImgBytes(((FileReference)fieldValue).getContent());
			} else {
				target.setMenuImgBytes(null);
			}
		} else if (EntitatResource.Fields.blackLogoImgFile.equals(fieldName)) {
			if (fieldValue != null) {
				target.setBlackLogoImgBytes(((FileReference)fieldValue).getContent());
			} else {
				target.setBlackLogoImgBytes(null);
			}
		} else if (EntitatResource.Fields.blackFaviconImgFile.equals(fieldName)) {
			if (fieldValue != null) {
				target.setBlackFaviconImgBytes(((FileReference)fieldValue).getContent());
			} else {
				target.setBlackFaviconImgBytes(null);
			}
		} else if (EntitatResource.Fields.blackMenuImgFile.equals(fieldName)) {
			if (fieldValue != null) {
				target.setBlackMenuImgBytes(((FileReference)fieldValue).getContent());
			} else {
				target.setBlackMenuImgBytes(null);
			}
		}
	}
}
