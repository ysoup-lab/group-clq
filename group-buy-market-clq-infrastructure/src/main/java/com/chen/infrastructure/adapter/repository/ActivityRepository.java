package com.chen.infrastructure.adapter.repository;

import com.chen.domain.activity.adapter.repository.IActivityRepository;
import com.chen.domain.activity.model.valobj.GroupBuyActivityDiscountVO;
import com.chen.domain.activity.model.valobj.SkuVo;
import com.chen.infrastructure.dao.IGroupBuyActivityDao;
import com.chen.infrastructure.dao.IGroupBuyDiscountDao;
import com.chen.infrastructure.dao.ISkuDao;
import com.chen.infrastructure.dao.po.GroupBuyActivity;
import com.chen.infrastructure.dao.po.GroupBuyDiscount;
import com.chen.infrastructure.dao.po.Sku;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/20 15:25
 * @Description TODO
 * @Copyright (c) 2025/4/20, CHINA
 */
@Repository
public class ActivityRepository  implements IActivityRepository {

    @Resource
    private IGroupBuyActivityDao groupBuyActivityDao;

    @Resource
    private IGroupBuyDiscountDao groupBuyDiscountDao;

    @Resource
    private ISkuDao skuDao;
    @Override
    public SkuVo querySkuById(String goodsId) {
        Sku sku = skuDao.querySkuByGoodsId(goodsId);
        return SkuVo.builder()
                .goodsId(sku.getGoodsId())
                .goodsName(sku.getGoodsName())
                .originalPrice(sku.getOriginalPrice())
                .build();
    }

    @Override
    public GroupBuyActivityDiscountVO queryGroupBuyActivityDiscountVo(String resource, String channel) {
        GroupBuyActivity groupBuyActivity = new GroupBuyActivity();
        groupBuyActivity.setSource(resource);
        groupBuyActivity.setChannel(channel);
        GroupBuyActivity groupBuyActivityReq = groupBuyActivityDao.queryValidGroupBuyActivity(groupBuyActivity);
        String discountId = groupBuyActivityReq.getDiscountId();
        GroupBuyDiscount groupBuyDiscount = groupBuyDiscountDao.queryGroupBuyActivityDiscountByDiscountId(discountId);

        GroupBuyActivityDiscountVO.GroupBuyDiscount groupBuyDiscount1 = GroupBuyActivityDiscountVO.GroupBuyDiscount.builder()
                .discountName(groupBuyDiscount.getDiscountName())
                .discountDesc(groupBuyDiscount.getDiscountDesc())
                .discountType(groupBuyDiscount.getDiscountType())
                .marketExpr(groupBuyDiscount.getMarketExpr())
                .marketPlan(groupBuyDiscount.getMarketPlan())
                .tagId(groupBuyDiscount.getTagId())
                .build();
        return GroupBuyActivityDiscountVO.builder()
                .activityId(groupBuyActivityReq.getActivityId())
                .activityName(groupBuyActivityReq.getActivityName())
                .source(groupBuyActivityReq.getSource())
                .channel(groupBuyActivityReq.getChannel())
                .goodsId(groupBuyActivityReq.getGoodsId())
                .groupBuyDiscount(groupBuyDiscount1)
                .groupType(groupBuyActivityReq.getGroupType())
                .takeLimitCount(groupBuyActivityReq.getTakeLimitCount())
                .target(groupBuyActivityReq.getTarget())
                .validTime(groupBuyActivityReq.getValidTime())
                .status(groupBuyActivityReq.getStatus())
                .startTime(groupBuyActivityReq.getStartTime())
                .endTime(groupBuyActivityReq.getEndTime())
                .tagId(groupBuyActivityReq.getTagId())
                .tagScope(groupBuyActivityReq.getTagScope())
                .build();
    }
}