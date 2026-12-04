package net.seijishikin.jp.normalize.manage.kanrensha.batch.distribution_all;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.test.MetaDataInstanceFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import net.seijishikin.jp.normalize.manage.kanrensha.batch.task_plan.RecordTaskPlanJobExecutionListner;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.UserPersonEntity;

/**
 * DistributionAllItemWriterTest単体テスト
 */
@SpringJUnitConfig
@SpringBootTest
@DirtiesContext(classMode = ClassMode.BEFORE_CLASS)
class DistributionAllItemWriterTest {
    // CHECKSTYLE:OFF MagicNumber

    /** テスト対象 */
    @Autowired
    private DistributionAllItemWriter distributionAllItemWriter;

    @Test
    @Tag("TableTruncate")
    void test() throws Exception {

        StepExecution stepExecution = getStepExecution();
        distributionAllItemWriter.beforeStep(stepExecution);

        UserPersonEntity entity1 = new UserPersonEntity();
        entity1.setEmail("qqq@example.com");

        UserPersonEntity entity2 = new UserPersonEntity();
        entity2.setEmail("rrr@example.com");

        List<UserPersonEntity> entities = new ArrayList<>();
        entities.add(entity1);
        entities.add(entity2);

        Chunk<UserPersonEntity> chunk = new Chunk<>(entities);

        // 例外なくメールが飛ぶのを目視で確認
        assertDoesNotThrow(() -> distributionAllItemWriter.write(chunk));
    }

    private StepExecution getStepExecution() {
        JobParameters jobParameters = new JobParametersBuilder()//
                .addString("messageTitle", "メンテナンスのお知らせ")//
                .addString("messageBody", "脆弱制によるメンテナンスを実施します")//
                .addLong(RecordTaskPlanJobExecutionListner.KEY_CODE, (long) 187).toJobParameters();
        return MetaDataInstanceFactory.createStepExecution(jobParameters);
    }

}
