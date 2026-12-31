package com.ajun.homework;

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/**
 * @author LeiWeiJun
 * @description
 */
@SuppressWarnings("all")
public class Homework03 {
    public static void main(String[] args) {
        HashMap hashMap = new HashMap();
        hashMap.put("Jack", 650);
        hashMap.put("Tom", 1200);
        hashMap.put("Smith", 2900);
        System.out.println("================================原始数据====================================");
        System.out.println(hashMap);
        System.out.println("===========================将jack的工资更改为2600元===============================================");
        hashMap.put("Jack", 2600);
        System.out.println(hashMap);
        System.out.println("===========================为所有员工工资加薪100元===============================================");
        Set keySet = hashMap.keySet();
        for (Object key : keySet) {
            hashMap.put(key, (Integer) hashMap.get(key) + 100);
        }
        System.out.println(hashMap);
        System.out.println("===========================遍历===============================================");
        for (Object key : keySet) {
            System.out.println(key);
        }

        Collection collection = hashMap.values();
        for (Object value : collection) {
            System.out.println(value);
        }


    }
}
