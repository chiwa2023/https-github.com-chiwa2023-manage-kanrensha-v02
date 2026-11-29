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
import net.seijishikin.jp.normalize.manage.kanrensha.entity.RiyoushaPartnerApiMasterEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.RiyoushaPartnerApiMasterRepository;
import net.seijishikin.jp.normalize.manage.kanrensha.utils.CreateLeastUserForTestUtil;

/**
 * CopyToRiyoushaPartnerApiLogic単体テスト
 */
@SpringJUnitConfig
@SpringBootTest
@DirtiesContext(classMode = ClassMode.BEFORE_CLASS)
@Sql("ChangeUserRoleLogicTest.sql")
class CopyToRiyoushaPartnerApiLogicTest {

    /** テスト対象 */
    @Autowired
    private CopyToRiyoushaPartnerApiLogic copyToRiyoushaPartnerApiLogic;

    /** 利用者APIパートナーマスタRepository */
    @Autowired
    private RiyoushaPartnerApiMasterRepository riyoushaPartnerApiMasterRepository;

    /** 登録済コード運営者 */
    private static final int managerCode = 12;
    /** 登録済コード個人 */
    private static final String personCode = "49261-2mMW-rB-Pl4zrX";

    @Test
    @Tag("TableTruncate")
    void testManager() throws Exception {

        copyToRiyoushaPartnerApiLogic.practice(UserRoleConstants.MANAGER, personCode, managerCode,
                CreateLeastUserForTestUtil.practice());

        // 返却値はコードなので使いにくい
        RiyoushaPartnerApiMasterEntity masterEntity = riyoushaPartnerApiMasterRepository.findAll().getLast();
        assertEquals("管理者 マリア花子", masterEntity.getAllName());
        // 本来は以下検証が続く
    }

    @Test
    @Tag("TableTruncate")
    void testPerson() throws Exception {

        copyToRiyoushaPartnerApiLogic.practice(UserRoleConstants.KANRENSHA_PERSON, personCode, managerCode,
                CreateLeastUserForTestUtil.practice());

        // 返却値はコードなので使いにくい
        RiyoushaPartnerApiMasterEntity masterEntity = riyoushaPartnerApiMasterRepository.findAll().getLast();
        assertEquals("迂回献金　ミカエル太郎", masterEntity.getAllName());
        // 本来は以下検証が続く
    }
}
