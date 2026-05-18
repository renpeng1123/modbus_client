package com.client.Socket.client;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class NettyClient {

    @Value("${remote.port}")
    private int port;
    @Value("${remote.ip}")
    private String ip;

    private SocketChannel socketChannel;

    @Autowired
    private ClientHandlerInitilizer clientHandlerInitilizer;

    public void sendMsg(Object message) {
        ChannelFuture channelFuture = socketChannel.writeAndFlush(message);
        try {
            ChannelFuture future = channelFuture.sync();
            if (future.isSuccess()) {
                log.info("-----发送成功!-----");
            } else {
                log.info("发送失败: {}", future.cause());
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @PostConstruct
    public void start() {
        Thread thread = new Thread() {
            private EventLoopGroup group = new NioEventLoopGroup();
            private Bootstrap bootstrap = new Bootstrap();

            @Override
            public void run() {
                group = new NioEventLoopGroup();
                bootstrap = new Bootstrap();
                bootstrap.group(group)
                        .channel(NioSocketChannel.class)
                        .remoteAddress(ip, port)
                        .option(ChannelOption.SO_KEEPALIVE, true)
                        .option(ChannelOption.TCP_NODELAY, true)
                        .handler(clientHandlerInitilizer);
                ChannelFuture future = bootstrap.connect();

                //客户端断线重连逻辑
                future.addListener((ChannelFutureListener) future1 -> {
                    if (future1.isSuccess()) {
                        log.info("-----连接服务端成功-----");
                    } else {
                        log.info("-----连接失败，进行断线重连-----");
                        future1.channel().eventLoop().schedule(() -> start(), 20, TimeUnit.SECONDS);
                    }
                });
                socketChannel = (SocketChannel) future.channel();
                try {
                    Channel channel = future.sync().channel();
                    channel.closeFuture().sync();
                } catch (InterruptedException e) {
                    log.error("netty client error:{}", e.getMessage());
                } finally {
                    group.shutdownGracefully();
                }
            }

            @PreDestroy
            public void destroy() {
                group.shutdownGracefully().syncUninterruptibly();
//                bootstrap.shutdownGracefully().syncUninterruptibly();
//                log.info("关闭成功");
            }

        };
        thread.start();

    }

}
