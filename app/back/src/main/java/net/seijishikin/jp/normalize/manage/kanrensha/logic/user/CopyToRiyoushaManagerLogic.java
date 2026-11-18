package net.seijishikin.jp.normalize.manage.kanrensha.logic.user;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Component;

import net.seijishikin.jp.normalize.common_tool.dto.LeastUserDto;
import net.seijishikin.jp.normalize.common_tool.dto.input.InputAccessDto;
import net.seijishikin.jp.normalize.common_tool.dto.input.InputAddressDto;
import net.seijishikin.jp.normalize.common_tool.dto.input.InputPersonNameDto;
import net.seijishikin.jp.normalize.common_tool.dto.kanrensha.KanrenshaPersonDto;
import net.seijishikin.jp.normalize.common_tool.dto.kanrensha.KanrenshaPersonMasterDto;
import net.seijishikin.jp.normalize.manage.kanrensha.constants.UserRoleConstants;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.riyousha.RiyoushaManagerDto;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.riyousha.RiyoushaPartnerApiDto;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.riyousha.SaveRiyoushaManagerCapsuleDto;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.KanrenshaPersonMasterEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.RiyoushaPartnerApiMasterEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.KanrenshaPersonMasterRepository;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.RiyoushaManagerMasterRepository;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.RiyoushaPartnerApiMasterRepository;
import net.seijishikin.jp.normalize.manage.kanrensha.service.kanrensha.GetKanrenshaPersonDtoService;
import net.seijishikin.jp.normalize.manage.kanrensha.service.riyousha.GetRiyoushaPartnerApiDtoService;
import net.seijishikin.jp.normalize.manage.kanrensha.service.riyousha.SaveRiyoushaManagerEntityService;

/**
 * 利用者運営者複写Logic
 */
@Component
public class CopyToRiyoushaManagerLogic {

    /** 利用者マスタRepository */
    @Autowired
    private RiyoushaManagerMasterRepository riyoushaManagerMasterRepository;

    /** 利用者運営者保存Service */
    @Autowired
    private SaveRiyoushaManagerEntityService saveRiyoushaManagerEntityService;

    /** 利用者運営者マスタRepository */
    @Autowired
    private RiyoushaPartnerApiMasterRepository riyoushaPartnerApiMasterRepository;

    /** 関連者APIパートナーマスタ取得Service */
    @Autowired
    private GetRiyoushaPartnerApiDtoService getRiyoushaPartnerApiDtoService;

    /** 関連者運営者マスタRepository */
    @Autowired
    private KanrenshaPersonMasterRepository kanrenshaPersonMasterRepository;

    /** 関連者運営者マスタ取得Service */
    @Autowired
    private GetKanrenshaPersonDtoService getKanrenshaPersonDtoService;

    /**
     * 処理を行う
     * 
     * @param role          複写元の権限
     * @param kanrenshaCode 関連者コード
     * @param riyoushaCode  利用者コード
     * @param userDto       ユーザ最小限
     * @return 保存運営者コード
     */
    public Integer practice(final String role, final String kanrenshaCode, final Integer riyoushaCode,
            final LeastUserDto userDto) {

        RiyoushaManagerDto riyoushaManagerDto = new RiyoushaManagerDto();
        if (UserRoleConstants.PARTNER_API.equals(role)) {

            RiyoushaPartnerApiDto resultDto = this.getPartnerDto(riyoushaCode);
            riyoushaManagerDto = this.createInsertDto(resultDto.getInputAddressDto(), resultDto.getInputAccessDto(),
                    resultDto.getInputPersonNameDto());
        }

        if (UserRoleConstants.KANRENSHA_PERSON.equals(role)) {
            KanrenshaPersonDto resultDto = this.getPersonDto(kanrenshaCode);

            riyoushaManagerDto = this.createInsertDto(resultDto.getInputAddressDto(), resultDto.getInputAccessDto(),
                    resultDto.getInputPersonNameDto());
        }

        SaveRiyoushaManagerCapsuleDto capsuleDto = new SaveRiyoushaManagerCapsuleDto();
        capsuleDto.setUserDto(userDto);
        capsuleDto.setRiyoushaManagerDto(riyoushaManagerDto);

        Integer newId = saveRiyoushaManagerEntityService.practice(capsuleDto);
        if (0 != newId) {
            return riyoushaManagerMasterRepository.findById(newId).get().getRiyoushaManagerMasterCode();
        }

        return null;
    }

    private RiyoushaManagerDto createInsertDto(final InputAddressDto inputAddressDto,
            final InputAccessDto inputAccessDto, final InputPersonNameDto inputPersonNameDto) {

        RiyoushaManagerDto riyoushaManagerDto = new RiyoushaManagerDto();
        riyoushaManagerDto.setInputAddressDto(inputAddressDto);
        riyoushaManagerDto.setInputAccessDto(inputAccessDto);
        riyoushaManagerDto.setInputPersonNameDto(inputPersonNameDto);
        riyoushaManagerDto.setIsCombineUser(false); // 紐づけはするけどuserデータが後

        return riyoushaManagerDto;
    }

    private RiyoushaPartnerApiDto getPartnerDto(final Integer riyoushaCode) {

        Optional<RiyoushaPartnerApiMasterEntity> optional = riyoushaPartnerApiMasterRepository
                .findFirstByRiyoushaPartnerApiMasterCodeAndIsLatestTrueOrderByRiyoushaPartnerApiMasterIdDesc(
                        riyoushaCode);

        if (optional.isEmpty()) {
            throw new EmptyResultDataAccessException("複写元の権限に紐づくデータが存在しません", 1);
        }

        return getRiyoushaPartnerApiDtoService.practice(optional.get());
    }

    private KanrenshaPersonDto getPersonDto(final String kanrenshaCode) {

        Optional<KanrenshaPersonMasterEntity> optional = kanrenshaPersonMasterRepository
                .findFirstByPersonKanrenshaCodeAndIsLatestTrueOrderByKanrenshaPersonMasterIdDesc(kanrenshaCode);

        if (optional.isEmpty()) {
            throw new EmptyResultDataAccessException("複写元の権限に紐づくデータが存在しません", 1);
        }

        KanrenshaPersonMasterDto masterDto = new KanrenshaPersonMasterDto();
        BeanUtils.copyProperties(optional.get(), masterDto);
        return getKanrenshaPersonDtoService.practice(masterDto);
    }

}
