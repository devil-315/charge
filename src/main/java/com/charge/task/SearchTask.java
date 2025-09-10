package com.charge.task;

import com.charge.entity.po.Chargedata;
import com.charge.service.ChargedataService;
import com.charge.utils.ChargeSearch;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@Slf4j
public class SearchTask {

    private ChargedataService chargedataService;

    @Scheduled(cron = "0 0 0 * * *")
    @Transactional(rollbackFor = Exception.class)
    public void executeTask() {
        log.info("执行定时任务，查询所有订单到数据库...");
        List<Chargedata> chargeData = ChargeSearch.Search();

        //TODO 保存到数据库
        log.info("数据库更新完成");
    }
}
