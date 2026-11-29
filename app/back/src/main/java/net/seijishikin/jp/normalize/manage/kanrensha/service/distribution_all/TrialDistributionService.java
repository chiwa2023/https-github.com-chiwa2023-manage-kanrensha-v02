package net.seijishikin.jp.normalize.manage.kanrensha.service.distribution_all;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

import net.seijishikin.jp.normalize.manage.kanrensha.dto.distribution_all.DistributionAllCapsuleDto;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.send_message.MailDataDto;
import net.seijishikin.jp.normalize.manage.kanrensha.dto.send_message.SendMaileResultDto;
import net.seijishikin.jp.normalize.manage.kanrensha.logic.send_message.SendMailUserLogic;

/**
 * ユーザ全配信試行Service
 */
@Service
public class TrialDistributionService {

    /** メール送信Logic */
    @Autowired
    private SendMailUserLogic sendMailUserLogic;

    /** 送信メールアドレス */
    @Value("${app.send.mail.address:test@example.com}")
    private String sendEmail;

    /**
     * 処理を行う
     * 
     * @param capsuleDto ユーザ全配信試行実行条件
     * @return レスポンス
     */
    public SendMaileResultDto practice(final DistributionAllCapsuleDto capsuleDto) {

        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setFrom(sendEmail); // 送信元メールアドレス
        mailMessage.setTo(capsuleDto.getMailAddTrial());
        // mailMessage.setCc(""); // cc不要
        // mailMessage.setBcc(""); // bcc不要
        mailMessage.setSubject(capsuleDto.getMessageTitle() + "：政治資金関連者標準化サイト");
        // mailMessage.setReplyTo("このアドレスに返信はできません");

        mailMessage.setText(capsuleDto.getMessageBody());

        MailDataDto mailDataDto = new MailDataDto();
        mailDataDto.setSimpleMailMessage(mailMessage);

        List<MailDataDto> listMailData = new ArrayList<>();
        listMailData.add(mailDataDto);

        return sendMailUserLogic.practice(listMailData, 0);

    }
}
