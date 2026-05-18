package com.client.Socket.handler;

import com.alibaba.fastjson.JSONObject;
import com.client.Socket.client.NettyClient;
import com.client.Socket.basics.CurrentData;
import com.client.Socket.codec.MessageEncoder;
import com.client.Socket.codec.MessageDecoder;
import com.client.Socket.basics.ModbusTcp;
import com.client.webSocket.WebSocketEndpoint;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.*;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import lombok.extern.log4j.Log4j2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Calendar;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@Component
@ChannelHandler.Sharable
@Log4j2
public class ClientServerHandler extends ChannelInboundHandlerAdapter {

    @Autowired
    private NettyClient nettyClient;

    @Autowired
    private WebSocketEndpoint webSocketEndpoint;


    private Logger logger = LoggerFactory.getLogger(ClientServerHandler.class);

    //日历
    private Calendar now = Calendar.getInstance();

    // 解码器
    private final MessageDecoder decoder;

    //编码器
    private final MessageEncoder encoder;

    //断线重连定时任务
    private ScheduledExecutorService ses;
    //断线重连开关
    private boolean reconnection = false;

    public ClientServerHandler() {

        this.encoder = new MessageEncoder();
        this.decoder = new MessageDecoder();
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws IOException {
        ByteBuf buf = (ByteBuf) msg;
        String byt = ByteBufUtil.hexDump(buf);
        // buffer中无数据 返回
        if (buf.readableBytes() <= 0) return;
        byte[] bytes = new byte[buf.readableBytes()];
        buf.readBytes(bytes);
        CurrentData currentData = decoder.dealBody(bytes, byt);
        log.info("=========接收到的数据=====:{}" , currentData.getDatas().toString());
        webSocketEndpoint.sendManyMessage(JSONObject.toJSONString(currentData.getDatas()));
    }

//    /**
//     * 处理业务逻辑
//     */
//    private void processPackageData(Header_ModbusTcp header_modbusTcp, String byt) {
//        // 消息类型
//        Integer messageType = header_modbusTcp.getType();
////        log.info("------>消息类型：{}", messageType);
//
////        // 心跳
//        if (ModbusTcp.HeartBeat == messageType) {
//            log.info("------>收到心跳消息：{}", messageType);
//
//        }
//        if (ModbusTcp.dataScour == messageType) {
//
//            log.info(currentData);
//        }
//
//    }

    /**
     * 通道建立连接
     * 建立通道后立即发送认证消息
     */
    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        if (reconnection) {
            ses.shutdownNow(); //强制终止断线重连任务
            ses = Executors.newSingleThreadScheduledExecutor();
            reconnection = false;
        }
        //        ByteBuf buffer = ctx.alloc().buffer();
//        buffer.writeBytes(new byte[]{
//                //包头信息
//                0x00,  0x00,  0x00,  0x01, 0x00,  0x00, 0x00, 0x01, 0x00, 0x00, 0x00, (byte)0x0C,
//                //包体信息
//                0x00, 0x03, 0x00, 0x00, 0x00, 0x06, 0x01, 0x04, 0x75, (byte) 0x94, 0x00, (byte)0x0A
//        });
//        ctx.channel().writeAndFlush(buffer);
////        logger.info("与服务端连接建立");
    }


//    @Autowired
//    private NettyClient nettyClient;


    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        logger.info("断线了......" + ctx.channel().id());
        ctx.close();
        //立即执行，并且每30秒执行一次
        ses = Executors.newSingleThreadScheduledExecutor();
        //设置断线重连时间间隔 30s
        ses.scheduleAtFixedRate(runnable, 0, 10, TimeUnit.SECONDS);
        super.channelInactive(ctx);

    }

    Runnable runnable = new Runnable() {
        public void run() {
            logger.info(".>>>>>>>>>开启断线重连.<<<<<<<<<.");
            reconnection = true;
            nettyClient.start();
        }
    };

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        if (evt instanceof IdleStateEvent) {
            IdleStateEvent idleStateEvent = (IdleStateEvent) evt;
            if (idleStateEvent.state() == IdleState.WRITER_IDLE) {
//                logger.info("------> 发送请求 <------");
//                向服务端发送消息
                ByteBuf byteBuf = Unpooled.copiedBuffer(ModbusTcp.palpitate);
                ctx.writeAndFlush(byteBuf);
            }
        } else {
            super.userEventTriggered(ctx, evt);
        }

    }

}
