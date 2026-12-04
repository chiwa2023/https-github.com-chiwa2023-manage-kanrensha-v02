package net.seijishikin.jp.normalize.manage.kanrensha.service.distribution_all;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.fail;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.TreeMap;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import net.seijishikin.jp.normalize.common_tool.dto.LeastUserDto;
import net.seijishikin.jp.normalize.manage.kanrensha.constants.TaskInfoConstants;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.distribution_all.DistributionAllCapsuleDto;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.task.InsertTaskPlanResultDto;
import net.seijishikin.jp.normalize.manage.kanrensha.service.year.SwitchYearInsertTaskPlanService;
import net.seijishikin.jp.normalize.manage.kanrensha.utils.CreateLeastUserForTestUtil;

/**
 * DistributionAllService単体テスト
 */
@SpringJUnitConfig
@SpringBootTest
@DirtiesContext(classMode = ClassMode.BEFORE_CLASS)
@Sql("DistributionAllServiceTest.sql")
class DistributionAllServiceTest {
    // CHECKSTYLE:OFF MagicNumber

    /** テスト対象 */
    @Autowired
    private DistributionAllService distributionAllService;

    /** タスク計画挿入Service */
    @Autowired
    private SwitchYearInsertTaskPlanService switchYearInsertTaskPlanService;

    @Test
    @Tag("ExternalService")
    void test() throws Exception {

        // タスク計画
        LeastUserDto userDto = CreateLeastUserForTestUtil.practice();
        LocalDateTime dateTimeStart = LocalDateTime.of(2026, 9, 13, 12, 34, 56);
        Map<String, String> mapParam = new TreeMap<>();
        InsertTaskPlanResultDto planDto = switchYearInsertTaskPlanService.practice(null, userDto, dateTimeStart,
                TaskInfoConstants.DISTRIBUTION_ALL, mapParam);

        // 全配信処理
        DistributionAllCapsuleDto capsuleDto = new DistributionAllCapsuleDto();
        capsuleDto.setMessageBody("脆弱性発覚につき緊急メンテナンスを行います");
        capsuleDto.setMessageTitle("メンテナンスのお知らせ");
        capsuleDto.setMailAddTrial("bcde@example.com");

        capsuleDto.setUserDto(userDto);

        // 正常に送信できている(内容は目視で確認)
        assertDoesNotThrow(() -> distributionAllService.practice(2026, capsuleDto, planDto));

        // 非同期なのでチェック不可

        fail("Not yet implemented");
    }

}
