package com.client.Socket.basics;

public interface ModbusTcp {


    /**
     * 请求数据
     *
     *  0x75,(byte)0x94  转换10进制数据就是  30100 即起始地址
     *  0x00,0x0A  转换10进制数据就是 10  请求十个寄存器的数据
     *
     *  如需修改请求起始地址，或者数量，修改这两个数据即可，其余数据均为modbus-tcp的标准协议数据
     *
     */
    byte[] palpitate = new byte[]{
            0x00,0x03,0x00,0x00,0x00,0x06,0x01,0x04,0x75,(byte)0x94,0x00,0x0A
    };
}
