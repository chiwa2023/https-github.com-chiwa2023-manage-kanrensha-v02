package net.seijishikin.jp.normalize.manage.kanrensha.logic.year.y2028;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import net.seijishikin.jp.normalize.manage.kanrensha.entity.LoginHistoryBaseEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.year.y2028.LoginHistory2028Entity;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.year.y2028.LoginHistory2028Repository;

/**
 * 前回のログイン状態を履歴に複写する(2028)
 */
@Component
public class SaveLoginStatusHistoryY2028Logic {

    /** ログイン履歴Respository(2028) */
    @Autowired
    private LoginHistory2028Repository loginHistory2028Repository;

    /**
     * 処理を行う
     *
     * @param baseEntity ログイン状態Entity
     */
    public Integer practice(final LoginHistoryBaseEntity baseEntity) {

        LoginHistory2028Entity historyEntity = new LoginHistory2028Entity();
        BeanUtils.copyProperties(baseEntity, historyEntity);
        historyEntity.setLoginHistoryId(0); // auto_increment明示

        return loginHistory2028Repository.save(historyEntity).getLoginHistoryId();
    }
}
