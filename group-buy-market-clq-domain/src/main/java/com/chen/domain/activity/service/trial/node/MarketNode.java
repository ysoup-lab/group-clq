package com.chen.domain.activity.service.trial.node;

import com.chen.domain.activity.model.entity.MarketProductEntity;
import com.chen.domain.activity.model.entity.TrialBalanceEntity;
import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.chen.domain.activity.model.valobj.SkuVo;
import com.chen.domain.activity.service.discount.IDiscountCService;
import com.chen.domain.activity.service.trial.AbstractGroupBuyMarketSupport;
import com.chen.domain.activity.service.trial.factory.DefaultActivityStrategyFactory;
import com.chen.domain.activity.service.trial.thread.QueryGroupBuyActivityDiscountVOThreadTask;
import com.chen.domain.activity.service.trial.thread.QuerySkuVOFromDBThreadTask;
import com.chen.types.design.framework.tree.StrategyHandler;
import com.chen.types.enums.ResponseCode;
import com.chen.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Map;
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

    @Resource
    private Map<String, IDiscountCService> discountCServiceMap;

    @Override
    protected void multiThread(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext)
            throws ExecutionException, InterruptedException, TimeoutException {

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
        dynamicContext.setSkuVO(skuVoFutureTask.get(timeout, TimeUnit.MINUTES));
    }

    @Override
    protected TrialBalanceEntity doApply(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {

        GroupBuyActivityDiscountVO groupBuyActivityDiscountVO = dynamicContext.getGroupBuyActivityDiscountVO();
        GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount = groupBuyActivityDiscountVO.getGroupBuyDiscount();
        SkuVo skuVo = dynamicContext.getSkuVO();


        IDiscountCService iDiscountCService = discountCServiceMap.get(groupBuyDiscount.getMarketPlan());

        if (null==iDiscountCService) throw new AppException(ResponseCode.E001.getCode(), ResponseCode.E001.getInfo());

        BigDecimal calculate = iDiscountCService.claculate(requestParameter.getUserId(), skuVo.getOriginalPrice(), groupBuyDiscount);
        dynamicContext.setDeductionPrice(calculate);


        return router(requestParameter, dynamicContext);
    }

    @Override
    public StrategyHandler<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> get(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        return endNode;
    }
}