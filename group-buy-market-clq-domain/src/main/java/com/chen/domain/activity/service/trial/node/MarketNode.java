package com.chen.domain.activity.service.trial.node;

import com.chen.domain.activity.model.entity.MarketProductEntity;
import com.chen.domain.activity.model.entity.TrialBalanceEntity;
import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.chen.domain.activity.model.valobj.SkuVo;
import com.chen.domain.activity.service.trial.AbstractGroupBuyMarketSupport;
import com.chen.domain.activity.service.trial.factory.DefaultActivityStrategyFactory;
import com.chen.domain.activity.service.trial.thread.QueryGroupBuyActivityDiscountVOThreadTask;
import com.chen.domain.activity.service.trial.thread.QuerySkuVOFromDBThreadTask;
import com.chen.types.design.framework.tree.StrategyHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.*;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 22:07
 * @Description TODO
 * @Copyright (c) 2025/4/19, CHINA
 */
@Slf4j
@Service
public class MarketNode extends AbstractGroupBuyMarketSupport
        <MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity>
{

    @Resource
    private ThreadPoolExecutor threadPoolExecutor;

    @Resource
    private EndNode endNode;
    @Override
    protected void multiThread(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws ExecutionException, InterruptedException, TimeoutException {
        QueryGroupBuyActivityDiscountVOThreadTask queryGroupBuyActivityDiscountVOThreadTask =
                new QueryGroupBuyActivityDiscountVOThreadTask(requestParameter.getSource(),
                        requestParameter.getChannel(), activityRepository);
        FutureTask<GroupBuyActivityDiscountVO> groupBuyActivityDiscountVOFutureTask =
                new FutureTask<>(queryGroupBuyActivityDiscountVOThreadTask);
        threadPoolExecutor.execute(groupBuyActivityDiscountVOFutureTask);
        QuerySkuVOFromDBThreadTask querySkuVOFromDBThreadTask = new QuerySkuVOFromDBThreadTask(requestParameter.getGoodsId(), activityRepository);
        FutureTask<SkuVo> skuVoFutureTask = new FutureTask<>(querySkuVOFromDBThreadTask);
        threadPoolExecutor.execute(skuVoFutureTask);

        dynamicContext.setGroupBuyActivityDiscountVO(groupBuyActivityDiscountVOFutureTask.get(timeout, TimeUnit.MINUTES));
        dynamicContext.setSkuVo(skuVoFutureTask.get(timeout, TimeUnit.MINUTES));


    }

    @Override
    protected TrialBalanceEntity doApply(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        return router(requestParameter, dynamicContext);
    }

    @Override
    public StrategyHandler<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> get(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        return endNode;
    }
}