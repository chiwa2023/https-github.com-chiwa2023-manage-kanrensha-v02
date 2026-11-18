package net.seijishikin.jp.normalize.manage.kanrensha.service.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import net.seijishikin.jp.normalize.common_tool.dto.LeastUserDto;
import net.seijishikin.jp.normalize.manage.kanrensha.constants.UserRoleConstants;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.UserRoleEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.utils.CreateLeastUserForTestUtil;

/**
 * ChangeUserRoleService単体テスト
 */
@SpringJUnitConfig
@SpringBootTest
@DirtiesContext(classMode = ClassMode.BEFORE_CLASS)
@Sql("ChangeUserRoleServiceTest.sql")
class ChangeUserRoleServiceTest { // NOPMD TooManyMethods
    // CHECKSTYLE:OFF MagicNumber

    /** テスト対象 */
    @Autowired
    private ChangeUserRoleService changeUserRoleService;

    /** 登録済コード運営者 */
    private static final int managerCode = 12;
    /** 登録済コードAPIパートナー */
    private static final int partnerCode = 22;
    /** 登録済コード個人 */
    private static final String personCode = "49261-2mMW-rB-Pl4zrX";

    @Test
    @Tag("TableTruncate") // NOPMD
    void testSameRole() throws Exception {

        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createManager(true));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_MANAGER);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);
        assertTrue(listAns00.isEmpty());
    }

    @Test
    @Tag("TableTruncate")
    void testAdd01() throws Exception {

        // 運営者権限→運営者・APIパートナー
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createManager(true));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_MANAGER);
        listNew00.add(UserRoleConstants.ROLE_PARTNER_API);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(2, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.MANAGER, entity00.getRole());
        assertEquals(managerCode, entity00.getRiyoushaCode());

        UserRoleEntity entity01 = listAns00.get(1);
        assertEquals(UserRoleConstants.PARTNER_API, entity01.getRole());
        assertEquals(0, entity01.getRiyoushaCode());
    }

    @Test
    @Tag("TableTruncate")
    void testAdd02() throws Exception {

        // APIパートナー権限→運営者・APIパートナー
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createPartnerApi(true));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_PARTNER_API);
        listNew00.add(UserRoleConstants.ROLE_MANAGER);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(2, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.PARTNER_API, entity00.getRole());
        assertEquals(partnerCode, entity00.getRiyoushaCode());

        UserRoleEntity entity01 = listAns00.get(1);
        assertEquals(UserRoleConstants.MANAGER, entity01.getRole());
        assertEquals(0, entity01.getRiyoushaCode());
    }

    @Test
    @Tag("TableTruncate")
    void testAdd03() throws Exception {

        // 運営者権限→運営者・APIパートナー・関連者個人
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createManager(true));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_MANAGER);
        listNew00.add(UserRoleConstants.ROLE_PARTNER_API);
        listNew00.add(UserRoleConstants.ROLE_KANRENSHA_PERSON);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(3, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.MANAGER, entity00.getRole());
        assertEquals(managerCode, entity00.getRiyoushaCode());

        UserRoleEntity entity01 = listAns00.get(1);
        assertEquals(UserRoleConstants.PARTNER_API, entity01.getRole());
        assertEquals(0, entity01.getRiyoushaCode());

        UserRoleEntity entity02 = listAns00.get(2);
        assertEquals(UserRoleConstants.KANRENSHA_PERSON, entity02.getRole());
        assertEquals("", entity02.getKanrenshaCode());
    }

    @Test
    @Tag("TableTruncate")
    void testAdd04() throws Exception {

        // 関連者個人権限→運営者・APIパートナー・関連者個人(コード維持)
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createPerson(true));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_MANAGER);
        listNew00.add(UserRoleConstants.ROLE_PARTNER_API);
        listNew00.add(UserRoleConstants.ROLE_KANRENSHA_PERSON);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(3, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.MANAGER, entity00.getRole());
        assertEquals(0, entity00.getRiyoushaCode());

        UserRoleEntity entity01 = listAns00.get(1);
        assertEquals(UserRoleConstants.PARTNER_API, entity01.getRole());
        assertEquals(0, entity01.getRiyoushaCode());

        UserRoleEntity entity02 = listAns00.get(2);
        assertEquals(UserRoleConstants.KANRENSHA_PERSON, entity02.getRole());
        assertEquals(personCode, entity02.getKanrenshaCode());
    }

    @Test
    @Tag("TableTruncate")
    void testDelete01() throws Exception {

        // 運営者(コードあり)・APIパートナー・関連者個人→運営者(コード維持)
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createManager(true));
        listOld00.add(this.createPartnerApi(false));
        listOld00.add(this.createPerson(false));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_MANAGER);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(1, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.MANAGER, entity00.getRole());
        assertEquals(managerCode, entity00.getRiyoushaCode());
    }

    @Test
    @Tag("TableTruncate")
    void testDelete02() throws Exception {

        // 運営者(コードあり)・APIパートナー・関連者個人→APIパートナー(運営者の中身をAPIパートナーに複写)
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createManager(true));
        listOld00.add(this.createPartnerApi(false));
        listOld00.add(this.createPerson(false));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_PARTNER_API);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(1, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.PARTNER_API, entity00.getRole());
        assertEquals(25, entity00.getRiyoushaCode());
    }

    @Test
    @Tag("TableTruncate")
    void testDelete03() throws Exception {

        // 関連者個人(コードあり)・運営者・APIパートナー→関連者個人(コード維持)
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createManager(false));
        listOld00.add(this.createPartnerApi(false));
        listOld00.add(this.createPerson(true));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_KANRENSHA_PERSON);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(1, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.KANRENSHA_PERSON, entity00.getRole());
        assertEquals(personCode, entity00.getKanrenshaCode());
    }

    @Test
    @Tag("TableTruncate")
    void testDelete04() throws Exception {

        // 関連者個人(コードあり)→運営者・パートナー(関連者個人の内容を複写)
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createPerson(true));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_PARTNER_API);
        listNew00.add(UserRoleConstants.ROLE_MANAGER);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(2, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.PARTNER_API, entity00.getRole());
        assertEquals(25, entity00.getRiyoushaCode());

        UserRoleEntity entity01 = listAns00.get(1);
        assertEquals(UserRoleConstants.MANAGER, entity01.getRole());
        assertEquals(0, entity01.getRiyoushaCode());
    }

    @Test
    @Tag("TableTruncate")
    void testDelete05() throws Exception {

        // 運営者・パートナー・追加関連者指定コード→関連者個人(指定コード複写)
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createManager(false));
        listOld00.add(this.createPartnerApi(true));
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_KANRENSHA_PERSON);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        editUserDto.setKanrenshaCode(personCode);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(1, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.KANRENSHA_PERSON, entity00.getRole());
        assertEquals(personCode, entity00.getKanrenshaCode());
    }

    @Test
    @Tag("TableTruncate")
    void testAdminSameRole() throws Exception {

        // SE権限があっても一致していれば変わりはない
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createManager(true));
        listOld00.add(this.createAdmin());
        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_MANAGER);
        listNew00.add(UserRoleConstants.ROLE_ADMIN);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);
        assertTrue(listAns00.isEmpty());
    }

    @Test
    @Tag("TableTruncate")
    void testAdminDelete00() throws Exception {

        // SE権限が維持されること・APIパートナーの内容が複写されること
        final LeastUserDto userDto = CreateLeastUserForTestUtil.practice();

        List<UserRoleEntity> listOld00 = new ArrayList<>();
        listOld00.add(this.createManager(false));
        listOld00.add(this.createPartnerApi(true));
        listOld00.add(this.createPerson(false));
        listOld00.add(this.createAdmin());

        List<String> listNew00 = new ArrayList<>();
        listNew00.add(UserRoleConstants.ROLE_MANAGER);
        listNew00.add(UserRoleConstants.ROLE_ADMIN);
        LeastUserDto editUserDto = CreateLeastUserForTestUtil.practice();
        editUserDto.setListRoles(listNew00);
        List<UserRoleEntity> listAns00 = changeUserRoleService.practice(listOld00, editUserDto, userDto);

        assertEquals(2, listAns00.size());

        UserRoleEntity entity00 = listAns00.get(0);
        assertEquals(UserRoleConstants.MANAGER, entity00.getRole());
        assertEquals(15, entity00.getRiyoushaCode());

        UserRoleEntity entity01 = listAns00.get(1);
        assertEquals(UserRoleConstants.ADMIN, entity01.getRole());
        assertEquals(0, entity01.getRiyoushaCode());

    }

    private UserRoleEntity createManager(final boolean hasDetail) {

        UserRoleEntity roleEntity = new UserRoleEntity();
        roleEntity.setRole(UserRoleConstants.MANAGER);

        if (hasDetail) {
            roleEntity.setRiyoushaCode(managerCode);
        }

        return roleEntity;
    }

    private UserRoleEntity createPartnerApi(final boolean hasDetail) {

        UserRoleEntity roleEntity = new UserRoleEntity();
        roleEntity.setRole(UserRoleConstants.PARTNER_API);

        if (hasDetail) {
            roleEntity.setRiyoushaCode(partnerCode);
        }

        return roleEntity;
    }

    private UserRoleEntity createPerson(final boolean hasDetail) {

        UserRoleEntity roleEntity = new UserRoleEntity();
        roleEntity.setRole(UserRoleConstants.KANRENSHA_PERSON);

        if (hasDetail) {
            roleEntity.setKanrenshaCode(personCode);
        }

        return roleEntity;
    }

    private UserRoleEntity createAdmin() {

        UserRoleEntity roleEntity = new UserRoleEntity();
        roleEntity.setRole(UserRoleConstants.ADMIN);

        return roleEntity;
    }

}
