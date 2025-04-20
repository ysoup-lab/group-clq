package com.chen.domain.activity.service.trial.thread;

import com.chen.domain.activity.adapter.repository.IActivityRepository;
import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;

import java.util.concurrent.Callable;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/20 15:13
 * @Description TODO
 * @Copyright (c) 2025/4/20, CHINA
 */
public class QueryGroupBuyActivityDiscountVOThreadTask implements Callable<GroupBuyActivityDiscountVO>{

    /**
     * 来源
     */
    private final String source;

    /**
     * 渠道
     */
    private final String channel;
    /**
     * 活动仓储
     */
    private final IActivityRepository activityRepository;

    public QueryGroupBuyActivityDiscountVOThreadTask(String source, String channel, IActivityRepository activityRepository) {
        this.source = source;
        this.channel = channel;
        this.activityRepository = activityRepository;
    }

    @Override
    public GroupBuyActivityDiscountVO call() throws Exception {
        return activityRepository.queryGroupBuyActivityDiscountVo(source, channel);
    }
}