package net.seijishikin.jp.normalize.manage.kanrensha.logic.year.y2028;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import net.seijishikin.jp.normalize.manage.kanrensha.entity.YearOptionEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.year.y2028.KanrenshaCombineOrg2028Entity;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.year.y2028.KanrenshaCombineOrg2028Repository;

/**
 * 関連者紐づけ登録有無選択肢取得Logic(2028)
 */
@Component
public class CheckExistKanrenshaCombineY2028Logic {

    /** 登録年(2028) */
    private static final int YEAR = 2028;

    /** 個人団体紐づけRepository(2028) */
    @Autowired
    private KanrenshaCombineOrg2028Repository kanrenshaCombineOrg2028Repository;

    /**
     * 処理を行う
     * 
     * @param personCode   個人関連者コード
     * @param orgCode      組織個人関連者コード
     * @param kanrenshaKbn 関連者区分
     * @return 年選択肢
     */
    public YearOptionEntity practice(final String personCode, final String orgCode, final Short kanrenshaKbn) {

        // 編集対象のデータが存在する確認
        List<KanrenshaCombineOrg2028Entity> list = kanrenshaCombineOrg2028Repository
                .findByPersonKanrenshaCodeAndOrgKanrenshaCodeAndKanrenshaKbnAndIsLatestTrue(personCode, orgCode,
                        kanrenshaKbn);

        YearOptionEntity entity = new YearOptionEntity();
        entity.setSelectedYear(YEAR);
        entity.setIsSelected(!list.isEmpty());

        return entity;
    }
}
