package net.seijishikin.jp.normalize.manage.kanrensha.logic.year.y2028;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import net.seijishikin.jp.normalize.manage.kanrensha.entity.TaskPlanBaseEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.entity.year.y2028.TaskPlan2028Entity;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.year.y2028.TaskPlan2028Repository;

/**
 * タスク計画履歴取得Logic(2028)
 */
@Component
public class SearchTaskHistoryY2028Logic {

    /** タスク計画Repository(2028) */
    @Autowired
    private TaskPlan2028Repository taskPlan2028Repository;

    /**
     * 処理を行う
     *
     * @param taskPlanCode タスク計画コード
     * @return タスク計画リスト
     */
    public List<TaskPlanBaseEntity> practice(final Integer taskPlanCode) {

        List<TaskPlanBaseEntity> list = new ArrayList<>();
        List<TaskPlan2028Entity> listByCode = taskPlan2028Repository
                .findByTaskPlanCodeOrderByInsertTimestampAsc(taskPlanCode);

        for (TaskPlan2028Entity entity : listByCode) {
            list.add(this.convertBaseEntity(entity));
        }

        return list;
    }

    private TaskPlanBaseEntity convertBaseEntity(final TaskPlan2028Entity entity) {

        TaskPlanBaseEntity entityCopy = new TaskPlanBaseEntity();
        BeanUtils.copyProperties(entity, entityCopy);

        return entityCopy;
    }
}
