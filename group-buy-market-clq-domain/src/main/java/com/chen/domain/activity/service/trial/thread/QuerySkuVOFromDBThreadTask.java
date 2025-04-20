package com.chen.domain.activity.service.trial.thread;

import com.chen.domain.activity.adapter.repository.IActivityRepository;
import com.chen.domain.activity.model.valobj.SkuVo;

import java.util.concurrent.Callable;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/20 15:47
 * @Description TODO
 * @Copyright (c) 2025/4/20, CHINA
 */
public class QuerySkuVOFromDBThreadTask implements Callable<SkuVo> {

    private final String goodsId;

    private final IActivityRepository activityRepository;

    public QuerySkuVOFromDBThreadTask(String goodsId, IActivityRepository activityRepository) {
        this.goodsId = goodsId;
        this.activityRepository = activityRepository;
    }
    @Override
    public SkuVo call() throws Exception {
        return activityRepository.querySkuById(goodsId);
    }
}