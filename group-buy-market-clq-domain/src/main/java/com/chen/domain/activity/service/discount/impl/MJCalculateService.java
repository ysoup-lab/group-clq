package com.chen.domain.activity.service.discount.impl;

import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.chen.domain.activity.service.discount.AbstractDiscountCService;
import com.chen.types.common.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/21 12:00
 * @Description TODO
 * @Copyright (c) 2025/4/21, CHINA
 */
@Slf4j
@Service("MJ")
public class MJCalculateService extends AbstractDiscountCService {

    @Override
    protected BigDecimal doCalculate(BigDecimal originalPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount) {
        String me = groupBuyDiscount.getMarketExpr();

        String[] split = me.split(Constants.SPLIT);
        BigDecimal x=new BigDecimal(split[0]);
        BigDecimal y=new BigDecimal(split[1]);

        if(originalPrice.compareTo(x)<0){
            return originalPrice;
        }
        BigDecimal subtract = originalPrice.subtract(y);
        if (subtract.compareTo(BigDecimal.ZERO)<=0){
            return new BigDecimal(0.01);
        }
        return subtract;
    }
}