package com.client.commons.utils;

import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class inaryOperater {


    private static final String[] BINARY_ARRAY = {
            "0000", "0001", "0010", "0011",
            "0100", "0101", "0110", "0111",
            "1000", "1001", "1010", "1011",
            "1100", "1101", "1110", "1111"};


    /**
     * @param bArray
     * @return 转换为二进制字符串
     */
    public static String bytes2BinaryStr(byte[] bArray) {
        StringBuilder outStr = new StringBuilder();
        int pos;
        for (byte b : bArray) {
            //高四位
            pos = (b & 0xF0) >> 4;
            outStr.append(BINARY_ARRAY[pos]);
            //低四位
            pos = b & 0x0F;
            outStr.append(BINARY_ARRAY[pos]);
        }
        return outStr.toString();

    }

    /**
     * BCD字节数组===>String
     *
     * @param bytes
     * @return 十进制字符串
     */
    public String bcd2String(byte[] bytes) {
        StringBuilder temp = new StringBuilder(bytes.length * 2);
        for (int i = 0; i < bytes.length; i++) {
            // 高四位
            temp.append((bytes[i] & 0xf0) >>> 4);
            // 低四位
            temp.append(bytes[i] & 0x0f);
        }
        return temp.toString().substring(0, 1).equalsIgnoreCase("0") ? temp.toString().substring(1) : temp.toString();
    }

    /**
     * 字符串==>BCD字节数组
     *
     * @param str
     * @return BCD字节数组
     */
    public static byte[] string2Bcd(String str) {
        // 奇数,前补零
        if ((str.length() & 0x1) == 1) {
            str = "0" + str;
        }

        byte ret[] = new byte[str.length() / 2];
        byte bs[] = str.getBytes();
        for (int i = 0; i < ret.length; i++) {

            byte high = ascII2Bcd(bs[2 * i]);
            byte low = ascII2Bcd(bs[2 * i + 1]);
            ret[i] = (byte) ((high << 4) | low);
        }
        return ret;
    }

    private static byte ascII2Bcd(byte asc) {
        if ((asc >= '0') && (asc <= '9'))
            return (byte) (asc - '0');
        else if ((asc >= 'A') && (asc <= 'F'))
            return (byte) (asc - 'A' + 10);
        else if ((asc >= 'a') && (asc <= 'f'))
            return (byte) (asc - 'a' + 10);
        else
            return (byte) (asc - 48);
    }

    /**
     * 二进制字符串转十进制数字
     */
    public static int binary2Decimal(String binarySource) {
        BigInteger bi = new BigInteger(binarySource, 2);    //转换为BigInteger类型
        return Integer.parseInt(bi.toString());        //转换成十进制
    }

    public static String binary2Decimal1(String binarySource) {
        BigInteger bi = new BigInteger(binarySource, 2);    //转换为BigInteger类型
        String strbi = bi.toString();
        if (strbi.length() == 1) {
            strbi = 0 + strbi;
        }
        return strbi;        //转换成十进制
    }

    /**
     * 二进制转十六进制string
     *
     * @param binary
     * @return
     */
    public static String toHexString(String binary) {

        StringBuilder sb = new StringBuilder();
        int len = binary.length();

        for (int i = 0; i < len / 4; i++) {
            //每4个二进制位转换为1个十六进制位
            String temp = binary.substring(i * 4, (i + 1) * 4);
            int tempInt = Integer.parseInt(temp, 2);
            String tempHex = Integer.toHexString(tempInt).toUpperCase();
            sb.append(tempHex);
        }

        return sb.toString();

    }

    /**
     * 汉字编码按 14bit
     * 区位编码，前 7 位为区码，后 7 位为位码；
     *
     * @param input
     * @return
     * @throws UnsupportedEncodingException
     */
    public static String string2Data(String input) {

        StringBuilder in = new StringBuilder();
        int remainder = input.length() / 14;

        List<String> list = new ArrayList<String>();
        int packetLength = input.length() / remainder;

        for (int i = 0; i < remainder - 1; i++) {
            list.add(input.substring(i * packetLength, i * packetLength + packetLength));
        }
        list.add(input.substring((remainder - 1) * packetLength, input.length()));
        for (int i = 0; i < list.size(); i++) {
            String ii1 = binary2Decimal1(list.get(i).substring(0, 7));
            String ii2 = binary2Decimal1(list.get(i).substring(7, list.get(i).length()));
//            System.out.println("区码位码:"+ii1+ii2);
            String code = CodeToChinese(ii1 + ii2);
//            System.out.println("汉字"+code);
            in.append(code);
        }
        return in.toString();
    }

    public static String CodeToChinese(String code) {
        String Chinese = "";
        for (int i = 0; i < code.length(); i += 4) {
            byte[] bytes = new byte[2];

            String lowCode = code.substring(i, i + 2);
            int tempLow = Integer.parseInt(lowCode);
            tempLow += 160;
            bytes[0] = (byte) tempLow;
            String highCode = code.substring(i + 2, i + 4);
            int tempHigh = Integer.parseInt(highCode);
            tempHigh += 160;
            bytes[1] = (byte) tempHigh;
            String chara = null;
            try {
                chara = new String(bytes, "GB2312");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
            Chinese += chara;
        }
        return Chinese;
    }

    /**
     * 字符串转区位编码
     *
     * @param chinese
     * @return
     */
    public static String getString(String chinese) {
        byte[] bs;
        String s = "";
        try {
            bs = chinese.getBytes("GB2312");

            for (int i = 0; i < bs.length; i++) {
                int a = Integer.parseInt(bytes2HexString(bs[i]), 16);
                s += (a - 0x80 - 0x20) + "";
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return s;
    }

    public static String bytes2HexString(byte b) {
        return bytes2HexString(new byte[]{b});
    }

    public static String bytes2HexString(byte[] b) {
        String ret = "";
        for (int i = 0; i < b.length; i++) {
            String hex = Integer.toHexString(b[i] & 0xFF);
            if (hex.length() == 1) {
                hex = '0' + hex;
            }
            ret += hex.toUpperCase();
        }
        return ret;
    }

    /**
     * 二进制字符串转字节数组
     *
     * @param input
     * @return
     */
    public static byte[] binaryStr2bytes(String input) {
        StringBuilder in = new StringBuilder(input);
        // 注：这里in.length() 不可在for循环内调用，因为长度在变化
        int remainder = in.length() % 8;
        if (remainder > 0)
            for (int i = 0; i < 8 - remainder; i++)
                in.append("0");
        byte[] bts = new byte[in.length() / 8];

        // Step 8 Apply compression
        for (int i = 0; i < bts.length; i++)
            bts[i] = (byte) Integer.parseInt(in.substring(i * 8, i * 8 + 8), 2);

        return bts;
    }

    /**
     * 字节数组转换为 radix进制
     *
     * @param bytes
     * @param radix 进制
     * @return
     */
    public static String bytes2radix(byte[] bytes, int radix) {
        return new BigInteger(1, bytes).toString(radix);// 这里的1代表正数
    }

    /**
     * 字符串转十六进制 ASC码
     *
     * @param value
     * @return
     */
    public static String stringToAscii(String value) {
        StringBuffer stringBuffer = new StringBuffer();
        char[] chars = value.toCharArray();
        for (char c : chars) {
            String hexString = Integer.toHexString((int) c);
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }

    /**
     * Ascii 转 string
     *
     * @param value
     * @return
     */
    public static String asciiToString(byte[] value) {
        StringBuffer sbu = new StringBuffer();

        for (int i = 0; i < value.length; i++) {
            sbu.append((char) Integer.parseInt(String.valueOf(value[i])));
        }
        return sbu.toString();
    }

}
