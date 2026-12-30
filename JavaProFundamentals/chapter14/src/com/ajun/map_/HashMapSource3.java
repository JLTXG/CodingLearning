package com.ajun.map_;

import java.util.HashMap;

/**
 * @author LeiWeiJun
 * @description DeBug
 */
@SuppressWarnings("all")
public class HashMapSource3 {
    public static void main(String[] args) {
        HashMap hashMap = new HashMap();
        for (int i = 1; i <= 13; i++) {
            hashMap.put(i, i);
        }
        hashMap.put("hahahaha", "hahahaha");
    }
}
