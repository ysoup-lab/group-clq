package com.chen.test.infrastructure.dao;

import com.alibaba.fastjson.JSON;
import com.chen.infrastructure.dao.IGroupBuyActivityDao;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

/*
 *
 *
 * @author 陈lee
 * @version V1.0.0
 * @Date 2025/4/19 19:53
 * @Copyright (c) 2025/4/19, CHINA
 */
@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
public class GroupBuyActivityDaoTest {
    @Autowired
    private IGroupBuyActivityDao groupBuyActivityDao;
    @Test
    public void test1(){
        List<com.chen.infrastructure.dao.po.GroupBuyActivity> groupBuyActivities = groupBuyActivityDao.queryGroupBuyActivityList();
        log.info("查询结果：{}", JSON.toJSONString(groupBuyActivities));
    }
}