package com.client.webSocket;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 前后端交互的类实现消息的接收推送
 *
 * @ServerEndpoint(value = "/test/one") 前端通过此URI和后端交互，建立连接
 * orgId 机构id
 */
@ServerEndpoint(value = "/nacelle_ws/{id}")
@Component
public class WebSocketEndpoint {
    //静态变量，用来记录当前在线连接数。应该把它设计成线程安全的。
    private static AtomicInteger onlineNum = new AtomicInteger();

    /**
     * 与某个客户端的连接会话，需要通过它来给客户端发送数据
     */
    private Session session;

    private static final Logger log = LoggerFactory.getLogger(WebSocketEndpoint.class);

    //群发送消息
    public void sendManyMessage(String message) throws IOException {
        ConcurrentHashMap<String, List<Session>> SessionMap = SessionListUtis.getAll();
        for (String key : SessionMap.keySet()) {
            sendInfo(key, message);
        }
    }

    //给指定用户发送信息
    public void sendInfo(String id, String message) {
        List<Session> sessions = SessionListUtis.getHashMap(id);
        if (sessions != null) {
            for (int i = 0; i < sessions.size(); i++) {
                try {
                    synchronized (sessions.get(i)) {
                        sessions.get(i).getBasicRemote().sendText(message);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    //回复当前心跳消息
    public void sendMessage(String message) throws IOException {
        if (this.session != null) {
            synchronized (this.session) {
//                log.info("给当前连接客户端主动发送数据：" + message);
                this.session.getBasicRemote().sendText(message);
            }
        }
    }

    //建立连接成功调用
    @OnOpen
    public void onOpen(Session session, @PathParam(value = "id") String id) {
        this.session = session;
        List<Session> list = SessionListUtis.getHashMap(id);
        if (list == null) {
            List<Session> sessions = new ArrayList<>();
            sessions.add(session);
            SessionListUtis.setHashMap(id, sessions);
        } else {
            list.add(session);
            SessionListUtis.setHashMap(id, list);
        }
        addOnlineCount();
//        log.info(id + "建立链接。当前链接数：" + onlineNum);
        try {
            sendInfo(id, id + "加入连接！");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //关闭连接时调用
    @OnClose
    public void onClose(Session session, @PathParam(value = "id") String id) {
        SessionListUtis.remove(id, session);
        subOnlineCount();
//        log.error(id + "断开webSocket链接。当前连接数：" + onlineNum);
    }

    //收到客户端信息
    @OnMessage
    public void onMessage(String message) throws IOException {
//        log.info("服务端收到客户端消息：{}", message);
        if (message.equals("ping")) {
            sendMessage(message);
        }
    }

    //错误时调用
    @OnError
    public void onError(Session session, Throwable throwable) {
//        log.error("发生错误");
        throwable.printStackTrace();
    }

    public static void addOnlineCount() {
        onlineNum.incrementAndGet();
    }

    public static void subOnlineCount() {
        onlineNum.decrementAndGet();
    }

}
