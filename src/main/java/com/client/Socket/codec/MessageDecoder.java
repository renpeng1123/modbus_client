package com.client.Socket.codec;

import com.client.Socket.basics.CurrentData;
import com.client.commons.utils.BitOperator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


/**
 * 消息解码器
 */
public class MessageDecoder {

    private static final Logger log = LoggerFactory.getLogger(MessageDecoder.class);
    //
    private BitOperator bitOperator;


    /**
     * 处理包头包体
     *
     * @param bytes
     * @param byt
     * @return
     */
//    public List<Header_ModbusTcp> dealHeader(byte[] bytes, String byt) {
//        List<Header_ModbusTcp> list = new ArrayList<>();
//        //标记初始值
//        int mark = 0;
//        for (int i = 1; i < bytes.length; i++) {
//            Header_ModbusTcp tcpMessage = new Header_ModbusTcp();
//            tcpMessage.setVersion(this.parseIntFromBytes(bytes, mark, 4));
//            tcpMessage.setType(this.parseIntFromBytes(bytes, mark + 4, 4));
//            tcpMessage.setLength(this.parseIntFromBytes(bytes, mark + 8, 4));
//            //创建数据段字节数组
//            byte[] data = new byte[tcpMessage.getLength()];
//            // 将数据段字节复制出来
//            System.arraycopy(bytes, mark + 12, data, 0, tcpMessage.getLength());
//            tcpMessage.setData(data);
//            list.add(tcpMessage);
//            //计算截取完一次之后的位置
//            mark = mark + 12 + tcpMessage.getLength();
//            //计算剩余长度
//            int yu = bytes.length - mark;
//            //剩余长度必须大于16 才能进行下一次截取
//            if (yu > 16) {
//                i = i + 1;
//            } else {
//                break;
//            }
//
//        }
//        return list;
//
//    }

    /**
     * 处理消息体
     *
     * @param bytes
     * @param byt
     * @return
     */
    public CurrentData dealBody(byte[] bytes, String byt) {
        CurrentData tcpMessage = new CurrentData();
        tcpMessage.setAffair(this.parseIntFromBytes(bytes, 0, 2));
        tcpMessage.setAgreement(this.parseIntFromBytes(bytes, 2, 2));
        tcpMessage.setLength(this.parseIntFromBytes(bytes, 4, 2));
        tcpMessage.setUnit(this.parseIntFromBytes(bytes, 6, 1));
        tcpMessage.setFunc(this.parseIntFromBytes(bytes, 7, 1));
        tcpMessage.setArray(this.parseIntFromBytes(bytes, 8, 1));
        int length = bytes.length-9;
        byte[] array = new byte[length];
        // 将数据段字节复制出来
        System.arraycopy(bytes, 9,array , 0, length);
        LinkedList<Integer> datas = new LinkedList<>();
        for (int i = 0; i < array.length/2; i++) {
            int data = this.parseIntFromBytes(array, 2 * i, 2);
            datas.add(data);
        }
        tcpMessage.setDatas(datas);
        return tcpMessage;
    }

    public MessageDecoder() {
        this.bitOperator = new BitOperator();
    }

    /**
     * 字节转换为 十进制数字
     */
    private int parseIntFromBytes(byte[] data, int startIndex, int length) {
        return this.parseIntFromBytes(data, startIndex, length, 0);
    }

    private int parseIntFromBytes(byte[] data, int startIndex, int length, int defaultVal) {
        try {
            // 字节数大于4,从起始索引开始向后处理4个字节,其余超出部分丢弃
            final int len = length > 4 ? 4 : length;
            byte[] tmp = new byte[len];
            System.arraycopy(data, startIndex, tmp, 0, len);
            return bitOperator.byteToInteger(tmp);
        } catch (Exception e) {
            log.error("解析整数出错:{}", e.getMessage());
            e.printStackTrace();
            return defaultVal;
        }
    }

    /**
     * 字节转String
     *
     * @param bArray
     * @return
     */

    public static String bytesToHexString(byte[] bArray, int startIndex, int length) {
        String sTemp;
        byte[] tmp = new byte[length];
        System.arraycopy(bArray, startIndex, tmp, 0, length);
        StringBuffer sb = new StringBuffer(length);

        for (int i = 0; i < bArray.length; i++) {
            sTemp = Integer.toHexString(0xFF & tmp[i]);
            if (sTemp.length() < 2) {
                sb.append(0);
            }
            sb.append(sTemp.toUpperCase());
        }
        return sb.toString();
    }

    /**
     * 转化十六进制编码为字符串
     */
    public static String toStringHex(String s) {
        byte[] baKeyword = new byte[s.length() / 2];
        for (int i = 0; i < baKeyword.length; i++) {
            try {
                baKeyword[i] = (byte) (0xff & Integer.parseInt(s.substring(i * 2, i * 2 + 2), 16));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        try {
            s = new String(baKeyword, "utf-8");//UTF-16le:Not
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        return s;
    }

//    public static void main(String[] args) {
//        //686561727442656174
//        byte[] palpitate = new byte[]{(byte) 0x68, (byte) 0x65, (byte) 0x61, (byte) 0x72, (byte) 0x74, (byte) 0x42, 0x65, 0x61, 0x74};
//        String str = bytesToHexString(palpitate, 0, palpitate.length);
//        System.out.println(toStringHex(str));
//    }


}
