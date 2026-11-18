package net.seijishikin.jp.normalize.manage.kanrensha.dto.user;

import java.io.Serializable;

import net.seijishikin.jp.normalize.common_tool.dto.DtoEntityInitialValueInterface;
import net.seijishikin.jp.normalize.common_tool.dto.FrameworkCapsuleDto;
import net.seijishikin.jp.normalize.common_tool.dto.LeastUserDto;

/**
 * ユーザ情報編集Dto
 */
public class EditUserPersonCapsuleDto extends FrameworkCapsuleDto // NOPMD DataClass
        implements Serializable, DtoEntityInitialValueInterface {

    /** Serialize id */
    private static final long serialVersionUID = 1L;

    /** タスク開始通知有無 */
    private Boolean isAlertTaskStart = INIT_BOOLEAN;

    /**
     * タスク開始通知有無を取得する
     *
     * @return タスク開始通知有無
     */
    public Boolean getIsAlertTaskStart() {
        return isAlertTaskStart;
    }

    /**
     * タスク開始通知有無を設定する
     *
     * @param isAlertTaskStart タスク開始通知有無
     */
    public void setIsAlertTaskStart(final Boolean isAlertTaskStart) {
        this.isAlertTaskStart = isAlertTaskStart;
    }

    /** タスク終了通知有無 */
    private Boolean isAlertTaskEnd = INIT_BOOLEAN;

    /**
     * タスク終了通知有無を取得する
     *
     * @return タスク終了通知有無
     */
    public Boolean getIsAlertTaskEnd() {
        return isAlertTaskEnd;
    }

    /**
     * タスク終了通知有無を設定する
     *
     * @param isAlertTaskEnd タスク終了通知有無
     */
    public void setIsAlertTaskEnd(final Boolean isAlertTaskEnd) {
        this.isAlertTaskEnd = isAlertTaskEnd;
    }

    /** 編集対象ユーザ最小限 */
    private LeastUserDto editUser = new LeastUserDto();

    /**
     * 編集対象ユーザ最小限を設定する
     * 
     * @return 編集対象ユーザ最小限
     */
    public LeastUserDto getEditUser() {
        return editUser;
    }

    /**
     * 編集対象ユーザ最小限を取得する
     * 
     * @param editUser 編集対象ユーザ最小限
     */
    public void setEditUser(final LeastUserDto editUser) {
        this.editUser = editUser;
    }

}
