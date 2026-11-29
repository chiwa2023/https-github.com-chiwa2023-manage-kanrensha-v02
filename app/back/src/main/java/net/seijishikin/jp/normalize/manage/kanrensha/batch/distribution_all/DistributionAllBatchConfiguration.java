package net.seijishikin.jp.normalize.manage.kanrensha.batch.distribution_all;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import net.seijishikin.jp.normalize.manage.kanrensha.batch.task_plan.RecordTaskPlanJobExecutionListner;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.UserPersonEntity;

/**
 * ユーザ全配信BatchConfiguration
 */
@Configuration
public class DistributionAllBatchConfiguration {

    /** 機能名 */
    private static final String FUNCTION_NAME = "distributionAll";

    /** Step(接尾語) */
    private static final String STEP = "Step";

    /** Job(接尾語) */
    private static final String JOB = "Job";

    /** Job名 */
    public static final String JOB_NAME = FUNCTION_NAME + JOB;

    /** Step名(削除) */
    public static final String STEP_SEND = FUNCTION_NAME + "Send" + STEP;

    /** 処理単位数 */
    private static final int CHUNK_SIZE = 50; // 1メールに対する同送件数

    /** ユーザ全配信ItemReader */
    @Autowired
    private DistributionAllItemReader distributionAllItemReader;

    /** ユーザ全配信ItemWriter */
    @Autowired
    private DistributionAllItemWriter distributionAllItemWriter;

    /** バッチジョブ実行リスナ */
    @Autowired
    private RecordTaskPlanJobExecutionListner recordTaskPlanJobExecutionListner;

    /**
     * Jobを返却する
     *
     * @param jobRepository ジョブレポジトリ
     * @param step          このConfigureで設定したステップ
     * @return Job
     */
    @Bean(JOB_NAME)
    protected Job getJob(final JobRepository jobRepository, @Qualifier(STEP_SEND) final Step stepSend) {

        return new JobBuilder(JOB_NAME, jobRepository).incrementer(new RunIdIncrementer())
                .listener(recordTaskPlanJobExecutionListner).flow(stepSend).end().build();
    }

    /**
     * StepSendを返却する
     *
     * @param jobRepository      jobRepository
     * @param transactionManager transactionManager
     * @return step
     */
    @Bean(STEP_SEND)
    protected Step getStepCsv(final JobRepository jobRepository, final PlatformTransactionManager transactionManager) {

        return new StepBuilder(STEP_SEND, jobRepository).<UserPersonEntity, UserPersonEntity>chunk(CHUNK_SIZE)
                .reader(distributionAllItemReader).writer(distributionAllItemWriter).build();
    }

}
