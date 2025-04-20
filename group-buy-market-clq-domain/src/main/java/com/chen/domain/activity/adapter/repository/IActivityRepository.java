package com.chen.domain.activity.adapter.repository;

import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.chen.domain.activity.model.valobj.SkuVo;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/20 13:53
 * @Description TODO
 * @Copyright (c) 2025/4/20, CHINA
 */
public interface IActivityRepository {
    SkuVo querySkuById(String goodsId);
    GroupBuyActivityDiscountVO queryGroupBuyActivityDiscountVo(String resource,String channel);
}