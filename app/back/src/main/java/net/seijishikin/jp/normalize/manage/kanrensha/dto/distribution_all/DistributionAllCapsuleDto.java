package net.seijishikin.jp.normalize.manage.kanrensha.dto.distribution_all;

import java.io.Serializable;

import net.seijishikin.jp.normalize.common_tool.dto.DtoEntityInitialValueInterface;
import net.seijishikin.jp.normalize.common_tool.dto.FrameworkCapsuleDto;

public class DistributionAllCapsuleDto extends FrameworkCapsuleDto //
        implements Serializable, DtoEntityInitialValueInterface {

    /** Serialize id */
    private static final long serialVersionUID = 1L;

    /** メッセージ内容 */
    private String messageBody = INIT_STRING;

    /** メッセージタイトル */
    private String messageTitle = INIT_STRING;

    /** テスト配信アドレス */
    private String mailAddTrial = INIT_STRING;

    public String getMessageBody() {
        return messageBody;
    }

    public void setMessageBody(String messageBody) {
        this.messageBody = messageBody;
    }

    public String getMessageTitle() {
        return messageTitle;
    }

    public void setMessageTitle(String messageTitle) {
        this.messageTitle = messageTitle;
    }

    public String getMailAddTrial() {
        return mailAddTrial;
    }

    public void setMailAddTrial(String mailAddTrial) {
        this.mailAddTrial = mailAddTrial;
    }

}
