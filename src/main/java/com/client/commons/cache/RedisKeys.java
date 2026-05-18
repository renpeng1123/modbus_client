package com.client.commons.cache;

/**
 * Redis Key管理
 */
public class RedisKeys {

    /**
     * 验证码Key
     */
    public static String getCaptchaKey(String key) {
        return "sys:captcha:" + key;
    }

    /**
     * accessToken Key
     */
    public static String getAccessTokenKey(String accessToken) {
        return "sys:access:" + accessToken;
    }

    /**
     * sys:user
     */
    public static String getSysUser(Long id) {
        return "sys:user:" + id;
    }

    /**
     * sys:period
     */
    public static String getPeriod() {
        return "sys:period";
    }

}
