package com.client.commons.cache;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@AllArgsConstructor
public class LoadingCache {



    /**
     * 启动时把所有类型数据加载到缓存里
     */
//    @Bean
//    public void run() {
//        JSONObject jsonObject = periodService.getEnable();
//        redisCache.savePeriod(jsonObject);
//    }

}
