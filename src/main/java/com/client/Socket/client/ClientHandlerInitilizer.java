package com.client.Socket.client;

import com.client.Socket.codec.Decoder4LoggingOnly;
import com.client.Socket.handler.ClientServerHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.timeout.IdleStateHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class ClientHandlerInitilizer extends ChannelInitializer<SocketChannel> {

    @Autowired
    private ClientServerHandler serverHandler;

    @Override
    protected void initChannel(SocketChannel socketChannel) throws Exception {
        socketChannel.pipeline()
                //设置心跳间隔时间
                .addLast(new IdleStateHandler(0, 1, 0))
                .addLast(new Decoder4LoggingOnly())
                //6144表示单条消息的最大长度，解码器在查找分隔符的时候，达到该长度还没找到的话会抛异常
//                .addLast(new DelimiterBasedFrameDecoder(6144,
//                        Unpooled.copiedBuffer(new byte[]{0x78, 0x78, 0x78, 0x78, (byte) 0x88, (byte) 0x88, (byte) 0x88, (byte) 0x88})))
                .addLast(serverHandler);

    }
}
