//package com.htcc.bdno3.Socket;
//
//import com.htcc.bdno3.codec.Decoder4LoggingOnly;
//import com.htcc.bdno3.handler.Bd3ServerHandler;
//import io.netty.bootstrap.ServerBootstrap;
//import io.netty.buffer.Unpooled;
//import io.netty.channel.*;
//import io.netty.channel.nio.NioEventLoopGroup;
//import io.netty.channel.socket.nio.NioServerSocketChannel;
//import io.netty.handler.codec.DelimiterBasedFrameDecoder;
//import io.netty.handler.timeout.IdleStateHandler;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.PostConstruct;
//import java.util.concurrent.TimeUnit;
//
//@Component
//public class NettyServer {
//
//    private Logger logger = LoggerFactory.getLogger(NettyServer.class);
//    private static int port;
//    private volatile boolean isRunning = false;
//
//    @Autowired
//    private Bd3ServerHandler serverHandler;
//
//    public NettyServer() {
//        this.port = 9005;
//    }
//
//    @PostConstruct()
//    public void start() throws Exception {
//        if (this.isRunning) {
//            throw new IllegalStateException(this.getName() + " is already started .");
//        }
//        this.isRunning = true;
//        new Thread(() -> {
//            try {
//                this.run();
//            } catch (Exception e) {
//                logger.error("Netty服务启动出错:{}", e.getMessage());
//                e.printStackTrace();
//            }
//        }, this.getName()).start();
//    }
//
//    public void run() {
//        // 服务端启动辅助类，用于设置TCP相关参数
//        ServerBootstrap bootstrap = new ServerBootstrap();
//        // 获取Reactor线程池
//        EventLoopGroup bossGroup = new NioEventLoopGroup();
//        EventLoopGroup workGroup = new NioEventLoopGroup();
//        // 设置为主从线程模型
//        bootstrap.group(bossGroup, workGroup)
//                // 设置服务端NIO通信类型
//                .channel(NioServerSocketChannel.class)
//                // 设置ChannelPipeline，也就是业务职责链，由处理的Handler串联而成，由从线程池处理
//                .childHandler(new ChannelInitializer<Channel>() {
//
//
//                    // 添加处理的Handler，通常包括消息编解码、业务处理，也可以是日志、权限、过滤等
//                    @Override
//                    protected void initChannel(Channel ch) throws Exception {
//                        // 获取职责链
//                        ChannelPipeline pipeline = ch.pipeline();
//                        // 设置超时时间
//                        ch.pipeline().addLast("idleStateHandler",
//                                new IdleStateHandler(15, 0, 0, TimeUnit.MINUTES));
//                        // 解码日志打印
//                        ch.pipeline().addLast(new Decoder4LoggingOnly());
//                        // 1024表示单条消息的最大长度，解码器在查找分隔符的时候，达到该长度还没找到的话会抛异常
//                        ch.pipeline().addLast(
//                                new DelimiterBasedFrameDecoder(6144,
//                                        // 以信源为包头，得到的消息不包含信源
////                                        Unpooled.copiedBuffer(new byte[] {0x00, 0x14}),
//                                        Unpooled.copiedBuffer(new byte[] { 0x78, 0x78, 0x78, 0x78, (byte) 0x88, (byte) 0x88, (byte) 0x88, (byte) 0x88})));
//                        ch.pipeline().addLast(serverHandler);
//
//                    }
//                })
//                // bootstrap 还可以设置TCP参数，根据需要可以分别设置主线程池和从线程池参数，来优化服务端性能。
//                // 其中主线程池使用option方法来设置，从线程池使用childOption方法设置。
//                // backlog表示主线程池中在套接口排队的最大数量，队列由未连接队列（三次握手未完成的）和已连接队列
//                .option(ChannelOption.SO_BACKLOG, 5)
//                // 表示连接保活，相当于心跳机制，默认为7200s
//                .childOption(ChannelOption.SO_KEEPALIVE, true);
//
//        try {
//            logger.info("=========Netty服务启动完毕========,端口:{}",port);
//            // 绑定端口，启动select线程，轮询监听channel事件，监听到事件之后就会交给从线程池处理
//            Channel channel = bootstrap.bind(port).sync().channel();
//            // 等待服务端口关闭
//            channel.closeFuture().sync();
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        } finally {
//            // 优雅退出，释放线程池资源
//            bossGroup.shutdownGracefully();
//            workGroup.shutdownGracefully();
//        }
//    }
//    private String getName() {
//        return "TCP-Server";
//    }
//}
