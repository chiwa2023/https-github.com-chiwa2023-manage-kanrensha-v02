package net.seijishikin.jp.normalize.manage.kanrensha.batch.distribution_all;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.test.MetaDataInstanceFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import net.seijishikin.jp.normalize.manage.kanrensha.entity.UserPersonEntity;

/**
 * DistributionAllItemReader単体テスト
 */
@SpringJUnitConfig
@SpringBootTest
@DirtiesContext(classMode = ClassMode.BEFORE_CLASS)
@Sql("DistributionAllItemReaderTest.sql")
class DistributionAllItemReaderTest {
    // CHECKSTYLE:OFF MagicNumber

    /** テスト対象 */
    @Autowired
    private DistributionAllItemReader distributionAllItemReader;

    @Test
    @Tag("TableTruncate")
    void test() throws Exception {

        distributionAllItemReader.beforeStep(this.getStepExecution());

        UserPersonEntity entity00 = distributionAllItemReader.read();
        assertEquals(82, entity00.getUserPersonId());

        UserPersonEntity entity01 = distributionAllItemReader.read();
        assertEquals(84, entity01.getUserPersonId());

        assertNull(distributionAllItemReader.read());
    }

    private StepExecution getStepExecution() {
        JobParameters jobParameters = new JobParametersBuilder().toJobParameters();
        return MetaDataInstanceFactory.createStepExecution(jobParameters);
    }

}
