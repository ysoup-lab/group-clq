package com.chen.types.design.framework.tree;
/*
 * 
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 21:17
 * @Description 策略映射器
 * @Copyright (c) 2025/4/19, CHINA
 */
public interface StrategyMapper<T,D,R> {
    /**
     * 获取待执行策略
     *
     * @param requestParameter 入参
     * @param dynamicContext   上下文
     * @return 返参
     * @throws Exception 异常
     */
    StrategyHandler<T, D, R> get(T requestParameter, D dynamicContext) throws Exception;
}