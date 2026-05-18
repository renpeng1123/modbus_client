package com.client.Socket.basics;

import lombok.Data;

import java.util.LinkedList;

/**
 * 当前数据内容
 */
@Data
public class CurrentData {
    //事务标识符
    private Integer affair;

    //协议标识符
    private Integer agreement;

    //长度
    private Integer length;

    //单元标识符
    private Integer unit;

    //功能码
    private Integer func;

    //字节数
    private Integer array;

    // 消息内容
    private LinkedList<Integer> datas;

}
