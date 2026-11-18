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
import net.seijishikin.jp.normalize.manage.kanrensha.dto.riyousha.SaveRiyoushaPartnerApiCapsuleDto;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.KanrenshaPersonMasterEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.RiyoushaManagerMasterEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.KanrenshaPersonMasterRepository;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.RiyoushaManagerMasterRepository;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.RiyoushaPartnerApiMasterRepository;
import net.seijishikin.jp.normalize.manage.kanrensha.service.kanrensha.GetKanrenshaPersonDtoService;
import net.seijishikin.jp.normalize.manage.kanrensha.service.riyousha.GetRiyoushaManagerDtoService;
import net.seijishikin.jp.normalize.manage.kanrensha.service.riyousha.SaveRiyoushaPartnerApiEntityService;

/**
 * 利用者APIパートナーへの複写Logic
 */
@Component
public class CopyToRiyoushaPartnerApiLogic {

    /** 利用者APIユーザ保存Service */
    @Autowired
    private SaveRiyoushaPartnerApiEntityService saveRiyoushaPartnerApiEntityService;

    /** 利用者運営者マスタRepository */
    @Autowired
    private RiyoushaManagerMasterRepository riyoushaManagerMasterRepository;

    /** 利用者運営者マスタRepository */
    @Autowired
    private RiyoushaPartnerApiMasterRepository riyoushaPartnerApiMasterRepository;

    /** 関連者運営者マスタRepository */
    @Autowired
    private KanrenshaPersonMasterRepository kanrenshaPersonMasterRepository;

    /** 関連者運営者マスタ取得Service */
    @Autowired
    private GetRiyoushaManagerDtoService getRiyoushaManagerDtoService;

    /** 関連者運営者マスタ取得Service */
    @Autowired
    private GetKanrenshaPersonDtoService getKanrenshaPersonDtoService;

    /**
     * 処理を行う
     * 
     * @param role          複写元権限
     * @param kanrenshaCode 関連者コード
     * @param riyoushaCode  利用者コード
     * @param userDto       ユーザ最小限
     * @return 保存Id
     */
    public Integer practice(final String role, final String kanrenshaCode, final Integer riyoushaCode,
            final LeastUserDto userDto) {

        RiyoushaPartnerApiDto riyoushaPartnerApiDto = new RiyoushaPartnerApiDto();
        if (UserRoleConstants.MANAGER.equals(role)) {
            RiyoushaManagerDto resultDto = this.getManagerDto(riyoushaCode);
            riyoushaPartnerApiDto = this.createInsertDto(resultDto.getInputAddressDto(), resultDto.getInputAccessDto(),
                    resultDto.getInputPersonNameDto());
        }
        if (UserRoleConstants.KANRENSHA_PERSON.equals(role)) {
            KanrenshaPersonDto resultDto = this.getPersonDto(kanrenshaCode);

            riyoushaPartnerApiDto = this.createInsertDto(resultDto.getInputAddressDto(), resultDto.getInputAccessDto(),
                    resultDto.getInputPersonNameDto());
        }

        SaveRiyoushaPartnerApiCapsuleDto capsuleDto = new SaveRiyoushaPartnerApiCapsuleDto();
        capsuleDto.setUserDto(userDto);
        capsuleDto.setRiyoushaPartnerApiDto(riyoushaPartnerApiDto);

        Integer newId = saveRiyoushaPartnerApiEntityService.practice(capsuleDto);
        if (0 != newId) {
            return riyoushaPartnerApiMasterRepository.findById(newId).get().getRiyoushaPartnerApiMasterCode();
        }

        throw new EmptyResultDataAccessException("複写できる対象が存在しません", 1);
    }

    private RiyoushaPartnerApiDto createInsertDto(final InputAddressDto inputAddressDto,
            final InputAccessDto inputAccessDto, final InputPersonNameDto inputPersonNameDto) {

        RiyoushaPartnerApiDto riyoushaManagerDto = new RiyoushaPartnerApiDto();
        riyoushaManagerDto.setInputAddressDto(inputAddressDto);
        riyoushaManagerDto.setInputAccessDto(inputAccessDto);
        riyoushaManagerDto.setInputPersonNameDto(inputPersonNameDto);
        riyoushaManagerDto.setIsCombineUser(false); // 紐づけはするけどuserデータが後

        return riyoushaManagerDto;
    }

    private RiyoushaManagerDto getManagerDto(final Integer riyoushaCode) {

        Optional<RiyoushaManagerMasterEntity> optional = riyoushaManagerMasterRepository
                .findFirstByRiyoushaManagerMasterCodeAndIsLatestTrueOrderByRiyoushaManagerMasterIdDesc(riyoushaCode);

        if (optional.isEmpty()) {
            throw new EmptyResultDataAccessException("複写元の権限に紐づくデータが存在しません", 1);
        }

        return getRiyoushaManagerDtoService.practice(optional.get());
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
