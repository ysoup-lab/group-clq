package com.chen.domain.activity.service.trial;

import com.chen.domain.activity.adapter.repository.IActivityRepository;
import com.chen.types.design.framework.tree.AbstractMultiThreadStrategyRouter;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 21:49
 * @Description TODO
 * @Copyright (c) 2025/4/19, CHINA
 */
public abstract class AbstractGroupBuyMarketSupport<MarketProductEntity,DynamicContext,TrialBalanceEntity >
//        extends AbstractStrategyRouter<MarketProductEntity,DynamicContext,TrialBalanceEntity > {
        extends AbstractMultiThreadStrategyRouter<MarketProductEntity,DynamicContext,TrialBalanceEntity > {

    protected long timeout = 500;

    @Resource
    protected IActivityRepository activityRepository;
    @Override
    protected void multiThread(MarketProductEntity requestParameter, DynamicContext dynamicContext) throws ExecutionException, InterruptedException, TimeoutException {
        //TODO
    }
}