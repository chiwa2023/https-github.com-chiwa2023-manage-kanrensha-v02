package net.seijishikin.jp.normalize.manage.kanrensha.logic.year.y2028;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import net.seijishikin.jp.normalize.manage.kanrensha.entity.PartnerAccessHistoryBaseEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.year.y2028.PartnerAccessHistory2028Entity;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.year.y2028.PartnerAccessHistory2028Repository;

/**
 * APIパートナー履歴保存Logic(2028)
 */
@Component
public class InsertPartnerApiAccessHistoryY2028Logic {

    /** APIパートナー履歴Repository(2028) */
    @Autowired
    private PartnerAccessHistory2028Repository partnerAccessHistory2028Repository;

    /**
     * 処理を行う
     * 
     * @param baseEntity APIパートナー履歴共通Entity
     * @return 保存Id
     */
    public Integer practice(final PartnerAccessHistoryBaseEntity baseEntity) {

        PartnerAccessHistory2028Entity entity = new PartnerAccessHistory2028Entity();
        BeanUtils.copyProperties(baseEntity, entity);
        entity.setPartnerAccessHistoryId(0); // auto increment明記

        return partnerAccessHistory2028Repository.save(entity).getPartnerAccessHistoryId();
    }
}
