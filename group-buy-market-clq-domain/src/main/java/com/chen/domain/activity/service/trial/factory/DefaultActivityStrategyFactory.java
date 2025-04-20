package com.chen.domain.activity.service.trial.factory;

import com.chen.domain.activity.model.entity.MarketProductEntity;
import com.chen.domain.activity.model.entity.TrialBalanceEntity;
import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.chen.domain.activity.model.valobj.SkuVo;
import com.chen.domain.activity.service.trial.node.RootNode;
import com.chen.types.design.framework.tree.StrategyHandler;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 21:54
 * @Description TODO
 * @Copyright (c) 2025/4/19, CHINA
 */
@Service
public class DefaultActivityStrategyFactory {
    private final RootNode  rootNode;

    public DefaultActivityStrategyFactory(RootNode rootNode) {
        this.rootNode = rootNode;
    }

    public StrategyHandler<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext
            , TrialBalanceEntity> strategyHandler(){
        return rootNode;
    }
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class DynamicContext {
        private GroupBuyActivityDiscountVO groupBuyActivityDiscountVO;
        private SkuVo skuVo;
    }
}