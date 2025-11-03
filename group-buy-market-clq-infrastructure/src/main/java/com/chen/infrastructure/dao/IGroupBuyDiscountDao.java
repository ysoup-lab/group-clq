package com.chen.infrastructure.dao;


import com.chen.infrastructure.dao.po.GroupBuyDiscount;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @description 折扣配置Dao
 * 拼团折扣数据访问映射，提供查询折扣列表和按ID查询折扣的方法
 * @create 2024-12-07 10:10
 */
@Mapper
public interface IGroupBuyDiscountDao {

    List<GroupBuyDiscount> queryGroupBuyDiscountList();
    GroupBuyDiscount queryGroupBuyActivityDiscountByDiscountId(String discountId);

}
