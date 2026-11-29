package net.seijishikin.jp.normalize.manage.kanrensha.logic.user;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import net.seijishikin.jp.normalize.manage.kanrensha.constants.UserRoleConstants;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.RiyoushaManagerMasterEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.RiyoushaManagerMasterRepository;
import net.seijishikin.jp.normalize.manage.kanrensha.utils.CreateLeastUserForTestUtil;

/**
 * CopyToRiyoushaManagerLogic単体テスト
 */
@SpringJUnitConfig
@SpringBootTest
@DirtiesContext(classMode = ClassMode.BEFORE_CLASS)
@Sql("ChangeUserRoleLogicTest.sql")
class CopyToRiyoushaManagerLogicTest {

    /** テスト対象 */
    @Autowired
    private CopyToRiyoushaManagerLogic copyToRiyoushaManagerLogic;

    /** 利用者運営者マスタRepository */
    @Autowired
    private RiyoushaManagerMasterRepository riyoushaManagerMasterRepository;

    /** 登録済コードAPIパートナー */
    private static final int partnerCode = 22;
    /** 登録済コード個人 */
    private static final String personCode = "49261-2mMW-rB-Pl4zrX";

    @Test
    @Tag("TableTruncate")
    void testPartner() throws Exception {

        // 返却値はコードなので使いにくい
        copyToRiyoushaManagerLogic.practice(UserRoleConstants.PARTNER_API, personCode, partnerCode,
                CreateLeastUserForTestUtil.practice());

        RiyoushaManagerMasterEntity masterEntity = riyoushaManagerMasterRepository.findAll().getLast();
        assertEquals("パートナー パウロ聡", masterEntity.getAllName());
        // 本来は以下検証が続く
    }

    @Test
    @Tag("TableTruncate")
    void testPerson() throws Exception {

        // 返却値はコードなので使いにくい
        copyToRiyoushaManagerLogic.practice(UserRoleConstants.KANRENSHA_PERSON, personCode, partnerCode,
                CreateLeastUserForTestUtil.practice());

        RiyoushaManagerMasterEntity masterEntity = riyoushaManagerMasterRepository.findAll().getLast();
        assertEquals("迂回献金　ミカエル太郎", masterEntity.getAllName());
        // 本来は以下検証が続く
    }
}
