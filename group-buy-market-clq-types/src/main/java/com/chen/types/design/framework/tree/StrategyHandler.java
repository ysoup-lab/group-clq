package com.chen.types.design.framework.tree;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 21:18
 * @Description 策略处理器
 * @Copyright (c) 2025/4/19, CHINA
 */
public interface StrategyHandler <T,D,R>{

    StrategyHandler DEFAULT = (T,D)->null;

    R apply(T request,D dynamicContext) throws Exception;
}