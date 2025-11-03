package com.chen.domain.activity.service.discount;

import com.chen.domain.activity.model.valobj.DiscountTypeEnum;
import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;

import java.math.BigDecimal;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/21 11:41
 * @Description TODO
 * @Copyright (c) 2025/4/21, CHINA
 */
public abstract class AbstractDiscountCService implements IDiscountCService{

    @Override
    public BigDecimal claculate(String userID, BigDecimal originalPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount) {
        if(DiscountTypeEnum.TAG.equals(groupBuyDiscount.getDiscountType())){
            boolean isCrow=filterTagId(userID,groupBuyDiscount.getTagId());
            if(!isCrow) return originalPrice;
        }
        return doCalculate(originalPrice,groupBuyDiscount);
    }

    protected abstract BigDecimal doCalculate(BigDecimal originalPrice, GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount);

    private boolean filterTagId(String userID, String tagId) {
        return true;
    }
}