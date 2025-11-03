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
 * @Date 2025/4/21 14:10
 * @Description TODO
 * @Copyright (c) 2025/4/21, CHINA
 */
@Slf4j
@Service("N")
public class NCalculateService extends AbstractDiscountCService {

    @Override
    protected BigDecimal doCalculate(BigDecimal originalPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount) {
        String marketExpr = groupBuyDiscount.getMarketExpr();

        return new BigDecimal(marketExpr);
    }
}