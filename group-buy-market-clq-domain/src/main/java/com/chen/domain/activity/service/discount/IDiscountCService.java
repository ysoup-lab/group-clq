package com.chen.domain.activity.service.discount;

import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;

import java.math.BigDecimal;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/21 11:20
 * @Copyright (c) 2025/4/21, CHINA
 */
public interface IDiscountCService {

    BigDecimal claculate(String userID, BigDecimal originalPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount);

}