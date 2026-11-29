package net.seijishikin.jp.normalize.manage.kanrensha.dto.distribution_all;

import java.io.Serializable;

import net.seijishikin.jp.normalize.common_tool.dto.DtoEntityInitialValueInterface;
import net.seijishikin.jp.normalize.common_tool.dto.FrameworkCapsuleDto;

/**
 * メッセージユーザ全配信実行Dto
 */
public class DistributionAllCapsuleDto extends FrameworkCapsuleDto // NOPMD DataClass
        implements Serializable, DtoEntityInitialValueInterface {

    /** Serialize id */
    private static final long serialVersionUID = 1L;

    /** メッセージ内容 */
    private String messageBody = INIT_STRING;

    /** メッセージタイトル */
    private String messageTitle = INIT_STRING;

    /** テスト配信アドレス */
    private String mailAddTrial = INIT_STRING;

    /**
     * メッセージ内容を指定する
     * 
     * @return メッセージ内容
     */
    public String getMessageBody() {
        return messageBody;
    }

    /**
     * メッセージ内容を設定する
     * 
     * @param messageBody メッセージ内容
     */
    public void setMessageBody(final String messageBody) {
        this.messageBody = messageBody;
    }

    /**
     * メッセージタイトルを指定する
     * 
     * @return メッセージタイトル
     */
    public String getMessageTitle() {
        return messageTitle;
    }

    /**
     * メッセージタイトルを設定する
     * 
     * @param messageTitle メッセージタイトル
     */
    public void setMessageTitle(final String messageTitle) {
        this.messageTitle = messageTitle;
    }

    /**
     * テスト配信アドレスを指定する
     * 
     * @return テスト配信アドレス
     */
    public String getMailAddTrial() {
        return mailAddTrial;
    }

    /**
     * テスト配信アドレスを設定する
     * 
     * @param mailAddTrial テスト配信アドレス
     */
    public void setMailAddTrial(final String mailAddTrial) {
        this.mailAddTrial = mailAddTrial;
    }

}
