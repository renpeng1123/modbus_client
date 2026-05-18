package com.client.task;//package com.nacelle.commons.task;

import com.client.Socket.client.NettyClient;
import com.client.Socket.handler.ClientServerHandler;
import io.netty.channel.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * kafka 生产测试类
 *
 * @author zhangwenjun
 * @since 2022-05-13
 */
@Slf4j
@Component
@Configurable
@EnableScheduling
@EnableAsync
public class MsgTask {
//
////    @Autowired
////    private WebSocketEndpoint webSocketEndpoint;
//
//    @Autowired
//    private ClientServerHandler clientServerHandler;
//
//    @Async
//    @Scheduled(cron = "*/3 * * * * ?")
//    public void run() {
//
//    }
//
//
}
