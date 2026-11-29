package net.seijishikin.jp.normalize.manage.kanrensha.service.distribution_all;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import net.seijishikin.jp.normalize.manage.kanrensha.dto.distribution_all.DistributionAllCapsuleDto;

/**
 * TrialDistributionService単体テスト
 */
@SpringJUnitConfig
@SpringBootTest
@DirtiesContext(classMode = ClassMode.BEFORE_CLASS)
class TrialDistributionServiceTest {

    /** テスト対象 */
    @Autowired
    private TrialDistributionService trialDistributionService;

    @Test
    @Tag("ExternalService")
    void test() throws Exception {

        DistributionAllCapsuleDto capsuleDto = new DistributionAllCapsuleDto();
        capsuleDto.setMessageBody("脆弱性発覚につき緊急メンテナンスを行います");
        capsuleDto.setMessageTitle("メンテナンスのお知らせ");
        capsuleDto.setMailAddTrial("bcde@example.com");

        // 正常に送信できている(内容は目視で確認)
        assertFalse(trialDistributionService.practice(capsuleDto).getIsFailure());
    }

}
