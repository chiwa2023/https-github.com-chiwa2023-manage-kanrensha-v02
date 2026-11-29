package net.seijishikin.jp.normalize.manage.kanrensha.batch.distribution_all;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.batch.core.annotation.BeforeStep;
import org.springframework.batch.core.step.StepExecution;
import org.springframework.batch.infrastructure.item.data.RepositoryItemReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import net.seijishikin.jp.normalize.manage.kanrensha.entity.UserPersonEntity;
import net.seijishikin.jp.normalize.manage.kanrensha.repository.UserPersonRepository;

/**
 * ユーザ全配信ItemReader
 */
@Component
public class DistributionAllItemReader extends RepositoryItemReader<UserPersonEntity> {

    /**
     * コンストラクタ
     * 
     * @param userPersonRepository ユーザ個人Repository
     */
    public DistributionAllItemReader(final @Autowired UserPersonRepository userPersonRepository) {

        super(userPersonRepository, new HashMap<>());
        super.setMethodName("findByIsLatestTrueAndUserPersonCodeGreaterThan");

        List<Object> list = new ArrayList<>();
        super.setArguments(list); // NOPMD
    }

    /**
     * BeforeStep
     *
     * @param stepExecution stepExecution
     */
    @BeforeStep
    public void beforeStep(final StepExecution stepExecution) {

        List<Object> list = new ArrayList<>();
        final int limitCode = 3;
        list.add(limitCode); // 特殊設定

        super.setArguments(list); // NOPMD
    }

}
