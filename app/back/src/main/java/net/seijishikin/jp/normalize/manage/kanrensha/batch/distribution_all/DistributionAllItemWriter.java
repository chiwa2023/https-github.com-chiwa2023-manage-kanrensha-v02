package net.seijishikin.jp.normalize.manage.kanrensha.batch.distribution_all;

import java.util.ArrayList;
import java.util.List;

import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Component;

import jakarta.persistence.EntityManagerFactory;
import net.seijishikin.jp.normalize.manage.kanrensha.batch.task_plan.RecordTaskPlanJobExecutionListner;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.send_message.MailDataDto;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.UserPersonEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.logic.send_message.SendMailUserLogic;

/**
 * ユーザ全配信ItemWriter
 */
@Component
public class DistributionAllItemWriter extends JpaItemWriter<UserPersonEntity> {

    /** 送信メールアドレス */
    @Value("${app.send.mail.address:test@example.com}")
    private String sendEmail;

    /** メール送信Logic */
    @Autowired
    private SendMailUserLogic sendMailUserLogic;

    /** メール送信先 */
    private static final String TO_MAIL = "info@normalize-jp-seijishikin.net";

    /** String初期文字列 */
    private static final String INIT_STRING = "";

    /** メール送信先 */
    private String messageTitle = INIT_STRING;

    /** メール送信先 */
    private String messageBody = INIT_STRING;

    /** タスク計画コード */
    private Integer taskPlanCode = 0;

    /**
     * コンストラクタ
     * 
     * @param entityManagerFactory EntityManagerFactory
     */
    public DistributionAllItemWriter(final @Autowired EntityManagerFactory entityManagerFactory) {
        super(entityManagerFactory);
    }

    /**
     * BeforeStep(読み取りファイル指定)
     *
     * @param stepExecution stepExecution
     */
    @BeforeStep
    public void beforeStep(final StepExecution stepExecution) {

        messageTitle = stepExecution.getJobParameters().getString("messageTitle");
        messageBody = stepExecution.getJobParameters().getString("messageBody");
        taskPlanCode = Math
                .toIntExact(stepExecution.getJobParameters().getLong(RecordTaskPlanJobExecutionListner.KEY_CODE));
    }

    /**
     * 書き込み処理
     */
    @Override
    public void write(final Chunk<? extends UserPersonEntity> items) {

        List<String> listAddress = new ArrayList<>();
        for (UserPersonEntity entity : items) {
            listAddress.add(entity.getEmail());
        }

        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setFrom(sendEmail); // 送信元メールアドレス
        mailMessage.setTo(TO_MAIL);
        // mailMessage.setCc(""); // cc不要
        mailMessage.setBcc(listAddress.toArray(new String[0]));
        mailMessage.setSubject(messageTitle + "：政治資金関連者標準化サイト");
        // mailMessage.setReplyTo("このアドレスに返信はできません");

        mailMessage.setText(messageBody);

        MailDataDto mailDataDto = new MailDataDto();
        mailDataDto.setSimpleMailMessage(mailMessage);

        List<MailDataDto> listMailData = new ArrayList<>();
        listMailData.add(mailDataDto);

        sendMailUserLogic.practice(listMailData, taskPlanCode);
    }

}
