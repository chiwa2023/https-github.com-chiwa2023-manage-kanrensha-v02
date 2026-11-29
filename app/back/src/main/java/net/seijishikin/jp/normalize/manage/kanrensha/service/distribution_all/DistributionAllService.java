package net.seijishikin.jp.normalize.manage.kanrensha.service.distribution_all;

import java.time.LocalDateTime;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import net.seijishikin.jp.normalize.common_tool.dto.LeastUserDto;
import net.seijishikin.jp.normalize.manage.kanrensha.batch.distribution_all.DistributionAllBatchConfiguration;
import net.seijishikin.jp.normalize.manage.kanrensha.batch.task_plan.RecordTaskPlanJobExecutionListner;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.distribution_all.DistributionAllCapsuleDto;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.task.InsertTaskPlanResultDto;
import net.seijishikin.jp.normalize.manage.kanrensha.service.util.SaveStackTraceService;

/**
 * メッセージユーザ全配信Service
 */
@Service
public class DistributionAllService {

    /** 起動をするJob */
    @Qualifier(DistributionAllBatchConfiguration.JOB_NAME)
    @Autowired
    private Job distributionAllBatchConfiguration;

    /** 起動をつかさどるランチャー */
    @Autowired
    private JobOperator jobOperator;

    /** StackTrace保存Service */
    @Autowired
    private SaveStackTraceService saveStackTraceService;

    /**
     * 処理を行う
     * 
     * @param year       発生年
     * @param capsuleDto 全配信実行条件Dto
     * @param planDto    タスク計画Dto
     */
    @Async
    public void practice(final Integer year, final DistributionAllCapsuleDto capsuleDto,
            final InsertTaskPlanResultDto planDto) {

        LeastUserDto userDto = capsuleDto.getUserDto();

        JobParameters jobParameters = new JobParametersBuilder(
                distributionAllBatchConfiguration.getJobParametersIncrementer().getNext(new JobParameters())) // NOPMD
                .addLocalDateTime("executeTime", LocalDateTime.now())
                .addString("messageTitle", capsuleDto.getMessageTitle()) //
                .addString("messageBody", capsuleDto.getMessageBody()) //
                .addLong("userId", (long) userDto.getUserPersonId()) //
                .addLong("userCode", (long) userDto.getUserPersonCode()) //
                .addString("userName", userDto.getUserPersonName()) //
                .addLong(RecordTaskPlanJobExecutionListner.KEY_YEAR, (long) year)
                .addLong(RecordTaskPlanJobExecutionListner.KEY_ID, (long) planDto.getTaskPlanId())
                .addLong(RecordTaskPlanJobExecutionListner.KEY_CODE, (long) planDto.getTaskPlanCode())
                .toJobParameters();

        try {
            jobOperator.run(distributionAllBatchConfiguration, jobParameters);

        } catch (Exception exception) { // NOPMD 業務的な理由から積極的に許容
            // ここで補足できる例外はバッチ起動に関する例外のみで、バッチ動作に関する例外は別で処理する
            saveStackTraceService.practice(exception, year, planDto.getTaskPlanCode());
        }
    }

}
