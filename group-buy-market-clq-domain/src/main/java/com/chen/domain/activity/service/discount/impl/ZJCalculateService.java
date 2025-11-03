package com.chen.domain.activity.service.discount.impl;

import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.chen.domain.activity.service.discount.AbstractDiscountCService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/21 14:11
 * @Description TODO
 * @Copyright (c) 2025/4/21, CHINA
 */
@Slf4j
@Service("ZJ")
public class ZJCalculateService extends AbstractDiscountCService {

    @Override
    protected BigDecimal doCalculate(BigDecimal originalPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount) {
        String marketExpr = groupBuyDiscount.getMarketExpr();
        BigDecimal subtract = originalPrice.subtract(new BigDecimal(marketExpr));
        if(subtract.compareTo(BigDecimal.ZERO)<=0) return new BigDecimal(0.01);
        return subtract;
    }
}