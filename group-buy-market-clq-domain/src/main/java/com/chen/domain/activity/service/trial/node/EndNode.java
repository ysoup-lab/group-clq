package com.chen.domain.activity.service.trial.node;

import com.chen.domain.activity.model.entity.MarketProductEntity;
import com.chen.domain.activity.model.entity.TrialBalanceEntity;
import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.chen.domain.activity.model.valobj.SkuVo;
import com.chen.domain.activity.service.trial.AbstractGroupBuyMarketSupport;
import com.chen.domain.activity.service.trial.factory.DefaultActivityStrategyFactory;
import com.chen.types.design.framework.tree.StrategyHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 22:09
 * @Description TODO
 * @Copyright (c) 2025/4/19, CHINA
 */
@Slf4j
@Service
public class EndNode extends AbstractGroupBuyMarketSupport
        <MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> {

    @Override
    protected TrialBalanceEntity doApply(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        GroupBuyActivityDiscountVO groupBuyActivityDiscountVO = dynamicContext.getGroupBuyActivityDiscountVO();
        SkuVo skuVo = dynamicContext.getSkuVO();
        BigDecimal dp = dynamicContext.getDeductionPrice();

        return TrialBalanceEntity.builder()
                .goodsId(skuVo.getGoodsId())
                .goodsName(skuVo.getGoodsName())
                .originalPrice(skuVo.getOriginalPrice())
                .deductionPrice(dp)
                .targetCount(groupBuyActivityDiscountVO.getTarget())
                .startTime(groupBuyActivityDiscountVO.getStartTime())
                .endTime(groupBuyActivityDiscountVO.getEndTime())
                .isVisible(false)
                .isEnable(false)
                .build();

    }

    @Override
    public StrategyHandler<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> get(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        return defaultStrategyHandler;
    }
}