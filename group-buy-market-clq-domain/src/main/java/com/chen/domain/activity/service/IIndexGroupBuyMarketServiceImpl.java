package com.chen.domain.activity.service;

import com.chen.domain.activity.model.entity.MarketProductEntity;
import com.chen.domain.activity.model.entity.TrialBalanceEntity;
import com.chen.domain.activity.service.trial.factory.DefaultActivityStrategyFactory;
import com.chen.types.design.framework.tree.StrategyHandler;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 22:15
 * @Description TODO
 * @Copyright (c) 2025/4/19, CHINA
 */
@Service
public class IIndexGroupBuyMarketServiceImpl  implements IIndexGroupBuyMarketService{
    @Resource
    private DefaultActivityStrategyFactory defaultActivityStrategyFactory;
    @Override
    public TrialBalanceEntity indexMarketTrial(MarketProductEntity marketProductEntity) throws Exception {
        StrategyHandler<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> strategyHandler = defaultActivityStrategyFactory.strategyHandler();
        TrialBalanceEntity apply = strategyHandler.apply(marketProductEntity, new DefaultActivityStrategyFactory.DynamicContext());
        return apply;
    }
}