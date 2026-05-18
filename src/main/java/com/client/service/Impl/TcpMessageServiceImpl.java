package com.client.service.Impl;

import com.client.commons.utils.DateUtils;
import com.client.model.TcpMessage;
import com.client.service.TcpMessageService;
import com.client.webSocket.WebSocketEndpoint;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


/**
 * 数据存储 服务实现类
 */
@Log4j2
@Service
@AllArgsConstructor
@Component
public class TcpMessageServiceImpl implements TcpMessageService {

    @Autowired
    private WebSocketEndpoint webSocketEndpoint;

    @Override
    public void dealMsg(TcpMessage tcpMessage) {
        String data = tcpMessage.getData();
        String num = data.substring(0,8);
        String timeStamp = String.valueOf(Long.parseLong(num, 16));
        String dateStr = DateUtils.stampToTime_s(timeStamp+"");
        log.info("数据:{}",dateStr);
        log.info("数据:{}",data);
        log.info("数据:{}",tcpMessage.toString());
    }



}