package com.client.Socket.codec;

import com.client.commons.utils.EncodeUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class MessageEncoder {
    //编码工具类
    private EncodeUtil encodeUtil;
    //分隔符
    private byte[] separation = new byte[]{0x78, 0x78, 0x78, 0x78, (byte) 0x88, (byte) 0x88, (byte) 0x88, (byte) 0x88};

    public MessageEncoder() {
        this.encodeUtil = new EncodeUtil();
    }

    /**
     * 集团客户认证请求信息编码
     */
//    public byte[] loginEncode(String token, Header_ModbusTcp header) {
////        header.setDataLength(40);
//        header.getCurrentDatas().get(0).setLength(32);
//        //token
//        char[] chars = token.toCharArray();
//        byte[] tokens = new byte[32];
//        for (int i = 0; i < chars.length; i++) {
//            //asc
//            String s = inaryOperater.stringToAscii(String.valueOf(chars[i]));
//            tokens[i] = encodeUtil.getByteFromString(s);
//        }
//        return doEncode(tokens, header);
//    }

    /**
     * 集团客户接入专播明文报文信息编码
     */
//    public byte[] broadcastPlainEncode(BroadcastPlain plain, Header_ModbusTcp header) {
//        //信息编号
//        byte[] msgNo = encodeUtil.integerTo4Bytes(plain.getMsgNo());
//        //发方类型
//        byte[] senderType = encodeUtil.integerTo1Bytes(plain.getSenderType());
//        //发方地址
//        byte[] senderAddress = encodeUtil.integerTo6Bytes(plain.getSenderAddress());
//        //收方类型
//        byte[] receiverType = encodeUtil.integerTo1Bytes(plain.getReceiverType());
//        //收方地址
//        byte[] receiverAddress = encodeUtil.integerTo6Bytes(plain.getReceiverAddress());
//        //出站链路方式
//        byte[] outMode = encodeUtil.integerTo1Bytes(plain.getOutboundLinkMode());
//        //信息类别
//        byte[] msgType = encodeUtil.integerTo1Bytes(plain.getMsgType());
//        //子类别
//        byte[] sonType = encodeUtil.integerTo1Bytes(plain.getSonType());
//        //信息内容
//        byte[] content = plain.getContent().getBytes(Charset.defaultCharset());
////        log.info("内容字节数组长度 : {}", content.length);
//        //信息长度
//        int msgLen = 21;
//        msgLen += msgType.length + sonType.length + content.length;
//        byte[] msgLength = encodeUtil.integerTo2Bytes((msgType.length + sonType.length + content.length) * 8);
////        log.info("信息内容长度 单位 bit : {}", msgLen);
//        //出站链路支撑信息
//        byte[] outSup = null;
//        if (plain.getOutboundLinkMode() == 1) {
//            outSup = new byte[3];
//            outSup[0] = encodeUtil.integerTo1Byte(plain.getSatellitePRNNo());
//            outSup[1] = encodeUtil.integerTo1Byte(plain.getBeamNo());
//            outSup[2] = encodeUtil.integerTo1Byte(plain.getFrequency());
//            msgLen += 3;
//        }
//        //设置数据长度
////        header.setDataLength(8 + msgLen);
//        header.getCurrentDatas().get(0).setLength(msgLen);
//
//        byte[] bytes = encodeUtil.concatAll(
//                msgNo,
//                senderType,
//                senderAddress,
//                receiverType,
//                receiverAddress,
//                outMode,
//                outSup,
//                msgLength,
//                msgType,
//                sonType,
//                content);
//        return doEncode(bytes, header);
//    }

    /**
     * 集团客户接入专播密文报文信息
     */
//    public byte[] broadcastCiphertextEncode(BroadcastCiphertext ciphertext, Header_ModbusTcp header) {
//        byte[] msgNo = encodeUtil.integerTo4Bytes(ciphertext.getMsgNo());
//        byte[] senderType = encodeUtil.integerTo1Bytes(ciphertext.getSenderType());
//        byte[] senderAddress = encodeUtil.integerTo6Bytes(ciphertext.getSenderAddress());
//        byte[] receiverType = encodeUtil.integerTo1Bytes(ciphertext.getReceiverType());
//        byte[] receiverAddress = encodeUtil.integerTo6Bytes(ciphertext.getReceiverAddress());
//        //身份认证请求码
//        byte[] idRequestCode = new byte[9];
//        String str = ciphertext.getIdRequestCode();
//        if (str.length() % 2 != 0) str = str.concat("0");
//        for (int i = 0, m = 0; i < str.length(); i += 2) {
//            idRequestCode[m] = encodeUtil.getByteFromString(str.substring(i, i + 2));
//            m++;
//        }
////        log.info("身份认证请求码: {}", idRequestCode.length);
//        //身份认证码
//        byte[] authCode = new byte[3];
//        String code = ciphertext.getIdAuthCode();
//        if (code.length() % 2 != 0) code = code.concat("0");
//        for (int i = 0, j = 0; i < code.length(); i += 2) {
//            authCode[j] = encodeUtil.getByteFromString(code.substring(i, i + 2));
//            j++;
//        }
////        log.info("身份认证码: {}", authCode.length);
//        byte[] outMode = encodeUtil.integerTo1Bytes(ciphertext.getOutboundLinkMode());
//        byte[] msgType = encodeUtil.integerTo1Bytes(ciphertext.getMsgType());
//        byte[] sonType = encodeUtil.integerTo1Bytes(ciphertext.getSonType());
//        byte[] content = ciphertext.getContent().getBytes(Charset.defaultCharset());
//        //信息长度
//        int msgLen = 33;
//        msgLen += msgType.length + sonType.length + content.length;
//        byte[] msgLength = encodeUtil.integerTo2Bytes((msgType.length + sonType.length + content.length) * 8);
////        log.info("信息内容长度 单位 bit : {}", msgLen);
//        //出站链路支撑信息
//        byte[] outSup = null;
//        if (ciphertext.getOutboundLinkMode() == 1) {
//            outSup = new byte[3];
//            outSup[0] = encodeUtil.integerTo1Byte(ciphertext.getSatellitePRNNo());
//            outSup[1] = encodeUtil.integerTo1Byte(ciphertext.getBeamNo());
//            outSup[2] = encodeUtil.integerTo1Byte(ciphertext.getFrequency());
//            msgLen += 3;
//        }
//        //设置数据长度
////        header.setDataLength(8 + msgLen);
//        header.getCurrentDatas().get(0).setLength(msgLen);
//
//        byte[] bytes = encodeUtil.concatAll(
//                msgNo,
//                senderType,
//                senderAddress,
//                receiverType,
//                receiverAddress,
//                idRequestCode,
//                authCode,
//                outMode,
//                outSup,
//                msgLength,
//                msgType,
//                sonType,
//                content);
//        return doEncode(bytes, header);
//    }

    /**
     * 集团客户接入广播信息
     */
//    public byte[] accessBroadcastEncode(AccessBroadcast access, Header_ModbusTcp header) {
//        byte[] msgNo = encodeUtil.integerTo4Bytes(access.getMsgNo());
//        byte[] senderType = encodeUtil.integerTo1Bytes(access.getSenderType());
//        byte[] senderAddress = encodeUtil.integerTo6Bytes(access.getSenderAddress());
//        byte[] receiverAddress = encodeUtil.integerTo3Bytes(access.getReceiverAddress());
//        byte[] attr = encodeUtil.integerTo1Bytes(access.getAttribute());
//        //周计数
//        byte[] beginWeek = encodeUtil.integerTo2Bytes(access.getBeginWeek());
//        //周内秒
//        byte[] second = encodeUtil.integerTo4Bytes(access.getWeekSecond());
//        //持续时间
//        byte[] duration = encodeUtil.integerTo2Bytes(access.getDuration());
//        //广播服务区
//        byte[] area = encodeUtil.integerTo1Bytes(access.getArea());
//        //出站链路方式
//        byte[] linkMode = encodeUtil.integerTo1Bytes(access.getOutboundLinkMode());
//        byte[] b;
//        if (access.getOutboundLinkMode() == 1) {
//            b = new byte[access.getBeamNum() * 2 + 1];
//            //波束数量
//            b[0] = encodeUtil.integerTo1Byte(access.getBeamNum());
//            int i = 1;
//            for (AccessBroadcastSup1 linkSup1 : access.getLinkSup1s()) {
//                b[i] = encodeUtil.integerTo1Byte(linkSup1.getPrnNo());
//                i++;
//                b[i] = encodeUtil.integerTo1Byte(linkSup1.getBeamNo());
//                i++;
//            }
//        } else {
//            b = new byte[5];
//            b[0] = encodeUtil.integerTo1Byte(access.getLinkSup2().getLngMark());
//            b[1] = encodeUtil.integerTo1Byte(access.getLinkSup2().getLng());
//            b[2] = encodeUtil.integerTo1Byte(access.getLinkSup2().getLat());
//            b[3] = encodeUtil.integerTo1Byte(access.getLinkSup2().getRadius());
//            b[4] = encodeUtil.integerTo1Byte(access.getLinkSup2().getCoverMulti());
//        }
//        //geo广播类别
//        byte[] geoType = encodeUtil.integerTo1Bytes(access.getGEOType());
//        //geo内容
//        byte[] geoContent = access.getGEOContent().getBytes(Charset.defaultCharset());
//        //mi广播类别 和 内容
//        byte[] miType = encodeUtil.integerTo1Bytes(access.getMIType());
//        byte[] miContent = encodeUtil.integerTo1Bytes(access.getMIContent());
//
//        //信息长度
//        int msgLen = 27;
//        msgLen += b.length + geoContent.length + miContent.length;
//        //设置数据长度
////        header.setDataLength(8 + msgLen);
//        header.getCurrentDatas().get(0).setLength(msgLen);
//
//        byte[] bytes = encodeUtil.concatAll(msgNo,
//                senderType,
//                senderAddress,
//                receiverAddress,
//                attr,
//                beginWeek,
//                second,
//                duration,
//                area,
//                linkMode,
//                b,
//                geoType,
//                geoContent,
//                miType,
//                miContent);
//        return doEncode(bytes, header);
//    }

    /**
     * 包装信息
     */
//    public byte[] doEncode(byte[] data, Header_ModbusTcp header) {
//        //信源
//        byte[] source = encodeUtil.integerTo2Bytes(header.getSource());
//        //信宿
//        byte[] host = encodeUtil.integerTo2Bytes(header.getHost());
//        //包序号
//        byte[] serial = encodeUtil.integerTo4Bytes(header.getSerial());
//        //当前数据项
//        byte[] dataItem = encodeUtil.integerTo1Bytes(header.getDataItem());
//        //当前数据总长度
//        byte[] dataLength = encodeUtil.integerTo2Bytes(header.getDataLength());
//        //重发标志
//        byte[] retrans = encodeUtil.integerTo1Bytes(header.getRetrans());
//        //重发数据项
//        byte[] retransDataItem = encodeUtil.integerTo1Bytes(header.getRetransDataItem());
//        //重发数据段总长度
//        byte[] retransDataLength = encodeUtil.integerTo2Bytes(header.getRetransDataLength());
//        //年
//        byte[] year = encodeUtil.integerTo2Bytes(header.getCurrentDataSegment().getYear());
//        //月
//        byte[] month = encodeUtil.integerTo1Bytes(header.getCurrentDataSegment().getMonth());
//        //日
//        byte[] day = encodeUtil.integerTo1Bytes(header.getCurrentDataSegment().getDay());
//        CurrentData currentData = header.getCurrentDatas().get(0);
//        //信息类型编号
//        byte[] type = encodeUtil.integerTo2Bytes(currentData.getType());
//        //信息内容长度
//        byte[] length = encodeUtil.integerTo2Bytes(currentData.getLength());
//
//        //合并字节数组
//        byte[] bytes = encodeUtil.concatAll(source,
//                host,
//                serial,
//                dataItem,
//                dataLength,
//                retrans,
//                retransDataItem,
//                retransDataLength,
//                year,
//                month,
//                day,
//                type,
//                length,
//                data,
//                separation);
//        return bytes;
//    }

}
