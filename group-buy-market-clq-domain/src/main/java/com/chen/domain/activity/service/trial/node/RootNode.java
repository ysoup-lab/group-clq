package com.chen.domain.activity.service.trial.node;

import com.alibaba.fastjson.JSON;
import com.chen.domain.activity.model.entity.MarketProductEntity;
import com.chen.domain.activity.model.entity.TrialBalanceEntity;
import com.chen.domain.activity.service.trial.AbstractGroupBuyMarketSupport;
import com.chen.domain.activity.service.trial.factory.DefaultActivityStrategyFactory;
import com.chen.types.design.framework.tree.StrategyHandler;
import com.chen.types.enums.ResponseCode;
import com.chen.types.exception.AppException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 21:48
 * @Description TODO
 * @Copyright (c) 2025/4/19, CHINA
 */
@Slf4j
@Service
public class RootNode extends AbstractGroupBuyMarketSupport
        <MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> {


    @Resource
    private SwitchNode switchNode;

    @Override
    protected TrialBalanceEntity doApply(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        log.info("拼团商品查询试算服务-RootNode userId:{} requestParameter:{}", requestParameter.getUserId(), JSON.toJSONString(requestParameter));
        if (StringUtils.isBlank(requestParameter.getUserId())||StringUtils.isBlank(requestParameter.getGoodsId())||
                StringUtils.isBlank(requestParameter.getSource())||StringUtils.isBlank(requestParameter.getChannel()))
            throw new AppException(ResponseCode.ILLEGAL_PARAMETER.getCode(), ResponseCode.ILLEGAL_PARAMETER.getInfo());
        return router(requestParameter, dynamicContext);
    }

    @Override
    public StrategyHandler<MarketProductEntity, DefaultActivityStrategyFactory.DynamicContext, TrialBalanceEntity> get(MarketProductEntity requestParameter, DefaultActivityStrategyFactory.DynamicContext dynamicContext) throws Exception {
        return switchNode;
    }
}