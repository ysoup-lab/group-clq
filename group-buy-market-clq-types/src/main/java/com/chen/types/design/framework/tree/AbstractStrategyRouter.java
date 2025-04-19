package com.chen.types.design.framework.tree;

import lombok.Getter;
import lombok.Setter;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 21:25
 * @Description TODO
 * @Copyright (c) 2025/4/19, CHINA
 */
public abstract class AbstractStrategyRouter <T,D,R> implements StrategyHandler<T,D,R>,StrategyMapper<T,D,R> {

    @Getter
    @Setter
    protected StrategyHandler<T, D, R> defaultStrategyHandler = StrategyHandler.DEFAULT;

    public R router(T requestParameter, D dynamicContext) throws Exception {
        StrategyHandler<T, D, R> strategyHandler = get(requestParameter, dynamicContext);
        if(null != strategyHandler) return strategyHandler.apply(requestParameter, dynamicContext);
        return defaultStrategyHandler.apply(requestParameter, dynamicContext);
    }

}