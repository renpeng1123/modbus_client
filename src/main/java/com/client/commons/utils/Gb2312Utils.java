package com.client.commons.utils;

import java.io.UnsupportedEncodingException;

public class Gb2312Utils {

    public static String go(String chinese) throws UnsupportedEncodingException {
        // 先把字符串按gb2312转成byte数组
        byte[] bytes = chinese.getBytes("gb2312");
        StringBuilder gbString = new StringBuilder();
        // 遍历数组
        String temp = null;
        for (byte b : bytes) {
            // 再用Integer中的方法，把每个byte转换成16进制输出
            temp = Integer.toHexString(b);
            // 截取
            temp = temp.substring(6, 8);
            gbString.append(temp.toUpperCase());
        }
        return gbString.toString();
    }


    public static void main(String[] args) throws UnsupportedEncodingException {
        System.out.println(go("测试11"));


    }
}
