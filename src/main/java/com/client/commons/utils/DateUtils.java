package com.client.commons.utils;


import cn.hutool.core.util.ObjectUtil;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

/**
 * 日期处理
 */
public class DateUtils {
    /**
     * 时间格式(yyyy-MM-dd)
     */
    public final static String DATE_PATTERN = "yyyy-MM-dd";
    /**
     * 时间格式(yyyy-MM-dd HH:mm:ss)
     */
    public final static String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";

    /**
     * 日期格式化 日期格式为：yyyy-MM-dd
     *
     * @param date 日期
     * @return 返回yyyy-MM-dd格式日期
     */
    public static String format(Date date) {
        return format(date, DATE_PATTERN);
    }

    /**
     * 日期格式化 日期格式为：yyyy-MM-dd
     *
     * @param date    日期
     * @param pattern 格式，如：DateUtils.DATE_TIME_PATTERN
     * @return 返回yyyy-MM-dd格式日期
     */
    public static String format(Date date, String pattern) {
        if (date != null) {
            SimpleDateFormat df = new SimpleDateFormat(pattern);
            return df.format(date);
        }
        return null;
    }

    /**
     * 日期解析
     *
     * @param date    日期
     * @param pattern 格式，如：DateUtils.DATE_TIME_PATTERN
     * @return 返回Date
     */
    public static Date parse(String date, String pattern) {
        try {
            return new SimpleDateFormat(pattern).parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }


    public static LocalDateTime getNow() {
        Date date = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.HOUR_OF_DAY, 8);
        Date newDate = c.getTime();
        ZoneId zoneId = ZoneId.systemDefault();
        LocalDateTime localDateTime = newDate.toInstant().atZone(zoneId).toLocalDateTime();
        return localDateTime;
    }

    public static String getNowStr() throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.HOUR_OF_DAY, 8);
        Date newDate = c.getTime();
        return simpleDateFormat.format(date);
    }

//    public static void main(String[] args) throws ParseException {
//        System.out.println(getNow());
//        System.out.println(getNowStr());
//    }


    public static String toDayString() {
        Date date = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.HOUR_OF_DAY, 8);
        Date newDate = c.getTime();
        c.setTime(newDate);
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH) + 1;
        int day = c.get(Calendar.DAY_OF_MONTH);
//        int hour = c.get(Calendar.HOUR);
//        int minute = c.get(Calendar.MINUTE);
//        int second = c.get(Calendar.SECOND);
//        int dayweek = c.get(Calendar.DAY_OF_WEEK);
//        String dayweek2 = dayweek == 0 ? "日" : dayweek + "";
        return year + "年" + month + "月" + day + "日";
    }


    //将时间戳转换为时间(毫秒级)
    public static String stampToTime_ms(String s){
        if(ObjectUtil.isEmpty(s)){
            return "";
        }
        //yyyy-MM-dd HH:mm:ss 转换的时间格式  可以自定义
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_PATTERN);
        //转换
        String time = sdf.format(new Date(Long.parseLong(s)));
        return time;
    }

    //将时间戳转换为时间(秒级)
    public static String stampToTime_s(String s){
        if(ObjectUtil.isEmpty(s)){
            return "";
        }
        //yyyy-MM-dd HH:mm:ss 转换的时间格式  可以自定义
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_PATTERN);
        //转换
        String time = sdf.format(new Date(Long.parseLong(s)*1000));
        return time;
    }

//    public static void main(String[] args) {
//        LocalDateTime createTime = LocalDateTime.now();
//        System.out.println(createTime.getYear()+"年"+createTime.getMonthValue()+"月"+createTime.getDayOfMonth()+"日");
//    }

}
