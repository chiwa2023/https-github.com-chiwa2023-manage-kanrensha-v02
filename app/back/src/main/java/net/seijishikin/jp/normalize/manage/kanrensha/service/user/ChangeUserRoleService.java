package net.seijishikin.jp.normalize.manage.kanrensha.service.user;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import net.seijishikin.jp.normalize.common_tool.dto.LeastUserDto;
import net.seijishikin.jp.normalize.manage.kanrensha.constants.UserRoleConstants;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.UserRoleEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.logic.user.CopyToRiyoushaManagerLogic;
import net.seijishikin.jp.normalize.manage.kanrensha.logic.user.CopyToRiyoushaPartnerApiLogic;

/**
 * ユーザ権限変更リストService
 */
@Service
public class ChangeUserRoleService {

    /** 利用者運営者へ複写Logic */
    @Autowired
    private CopyToRiyoushaManagerLogic copyToRiyoushaManagerLogic;

    /** 利用者APIパートナーへ複写Logic */
    @Autowired
    private CopyToRiyoushaPartnerApiLogic copyToRiyoushaPartnerApiLogic;

    /** 権限接頭語 */
    private static final String ROLE = "ROLE_";

    /** 空白文字 */
    private static final String BLANK = "";

    /**
     * 処理を行う
     * 
     * @param listOld     旧リスト
     * @param editUserDto ユーザ編集情報
     * @param userDto     ユーザ最小限
     * @return ユーザ権限リスト
     */
    public List<UserRoleEntity> practice(final List<UserRoleEntity> listOld, final LeastUserDto editUserDto,
            final LeastUserDto userDto) {

        List<String> listNew = editUserDto.getListRoles();

        List<UserRoleEntity> listAns = new ArrayList<>();
        // 権限内容に変更がない場合は空リスト
        if (this.checkSame(listOld, listNew)) {
            return listAns;
        }

        List<String> oldDetailList = this.getExistMasterList(listOld);
        boolean isWriteDetail = false;
        for (String keyRole : listNew) {
            String role = keyRole.substring(ROLE.length(), keyRole.length());
            boolean isContain = oldDetailList.contains(role);
            UserRoleEntity entity = this.createEntity(listOld, role, isContain, editUserDto.getKanrenshaCode());
            if (isContain) {
                isWriteDetail = true;
            }
            listAns.add(entity);
        }

        // 何らかの形で詳細を設定した場合はそのまま離脱する
        if (isWriteDetail) {
            return listAns;
        }

        // 詳細を設定できなかった(詳細が入っている値を消してしまった)場合、最初の権限に値を入れる
        String changeRole = listNew.get(0);
        String oldRole = oldDetailList.get(0);
        switch (changeRole) {
            // 運営者
            case UserRoleConstants.ROLE_MANAGER:
                UserRoleEntity tmpEntityMan = this.getEntityByRole(listOld, oldRole);
                listAns.get(0).setRiyoushaCode(copyToRiyoushaManagerLogic.practice(oldRole,
                        tmpEntityMan.getKanrenshaCode(), tmpEntityMan.getRiyoushaCode(), userDto));
                break;

            // APIパートナー
            case UserRoleConstants.ROLE_PARTNER_API:
                UserRoleEntity tmpEntityApi = this.getEntityByRole(listOld, oldRole);
                listAns.get(0).setRiyoushaCode(copyToRiyoushaPartnerApiLogic.practice(oldRole,
                        tmpEntityApi.getKanrenshaCode(), tmpEntityApi.getRiyoushaCode(), userDto));
                break;

            // 関連者個人
            case UserRoleConstants.ROLE_KANRENSHA_PERSON:
                listAns.get(0).setKanrenshaCode(editUserDto.getKanrenshaCode());
                break;
            default:
                throw new IllegalArgumentException("Unexpected value: " + changeRole);
        }

        return listAns;

    }

    private boolean checkSame(final List<UserRoleEntity> listOld, final List<String> listNew) {

        // サイズが異なる場合は必ず何らかの形でリストを返す必要がある
        if (listOld.size() != listNew.size()) {
            return false;
        }

        // サイズが一緒で内容に変更がある場合必ず何らかのリストを返す
        for (UserRoleEntity entity : listOld) {
            boolean isMatch = false;
            for (String role : listNew) {
                if (entity.getRole().equals(role.substring(ROLE.length(), role.length()))) {
                    isMatch = true;
                    break;
                }
            }
            if (!isMatch) {
                return false;
            }
        }

        return true;
    }

    private UserRoleEntity createEntity(final List<UserRoleEntity> listOld, final String role, final boolean hasMaster,
            final String kanrenshaCode) {

        if (hasMaster) {
            // 旧リストに関連者コードまたは利用者コードが入っているデータがあれば旧データをそのまま返す
            for (UserRoleEntity entity : listOld) {
                if (role.equals(entity.getRole())) {
                    UserRoleEntity entityCopy = new UserRoleEntity(); // NOPMD NewInstanceInLoop
                    BeanUtils.copyProperties(entity, entityCopy);
                    return entityCopy;
                }
            }
            // すでに権限が存在していることは確認しているので事実上デッドコード
            UserRoleEntity entity = new UserRoleEntity();
            entity.setRole(role);
            return entity;

        } else {
            // 追加になっている場合は権限を設定して戻す
            UserRoleEntity entity = new UserRoleEntity();
            entity.setRole(role);
            if (UserRoleConstants.KANRENSHA_PERSON.equals(role)) {
                entity.setKanrenshaCode(kanrenshaCode);
            }

            return entity;
        }
    }

    private List<String> getExistMasterList(final List<UserRoleEntity> listOld) {

        List<String> listAns = new ArrayList<>();

        // 紐づけコードが存在する場合は候補リストとする
        for (UserRoleEntity entity : listOld) {
            if (0 != entity.getRiyoushaCode() || !BLANK.equals(entity.getKanrenshaCode())) {
                listAns.add(entity.getRole());
            }
        }

        // APIパートナー→運営者→関連者個人
        listAns.sort(Comparator.reverseOrder());

        return listAns;
    }

    private UserRoleEntity getEntityByRole(final List<UserRoleEntity> listOld, final String role) {

        for (UserRoleEntity entity : listOld) {
            if (role.equals(entity.getRole())) {
                return entity;
            }
        }

        return null;
    }
}
