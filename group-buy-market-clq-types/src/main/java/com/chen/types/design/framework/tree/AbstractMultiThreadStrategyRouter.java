package com.chen.types.design.framework.tree;

import lombok.Getter;
import lombok.Setter;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/20 10:46
 * @Description TODO
 * @Copyright (c) 2025/4/20, CHINA
 */
public abstract class AbstractMultiThreadStrategyRouter <T,D,R>
        implements StrategyHandler<T,D,R>,StrategyMapper<T,D,R>{


    @Getter
    @Setter
    protected StrategyHandler<T, D, R> defaultStrategyHandler = StrategyHandler.DEFAULT;

    public R router(T requestParameter, D dynamicContext) throws Exception{
        StrategyHandler<T, D, R> strategyHandler = get(requestParameter, dynamicContext);
        if (null != strategyHandler)  return strategyHandler.apply(requestParameter, dynamicContext);
        return defaultStrategyHandler.apply(requestParameter, dynamicContext);
    }
    @Override
    public R apply(T request, D dynamicContext) throws Exception {
        // 异步加载数据
        multiThread(request, dynamicContext);
        // 业务流程受理
        return doApply(request, dynamicContext);
    }

    /**
     * 异步加载数据
     */
    protected abstract void multiThread(T requestParameter, D dynamicContext) throws ExecutionException, InterruptedException, TimeoutException;
    /**
     * 业务流程受理
     */
    protected abstract R doApply(T requestParameter, D dynamicContext) throws Exception;


}