package com.client.model;

import lombok.*;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true)
@Builder
public class TcpMessage implements Serializable {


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

    //数据
    private String data;

}