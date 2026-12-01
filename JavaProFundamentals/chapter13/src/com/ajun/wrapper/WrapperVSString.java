package com.ajun.wrapper;

/**
 * @author LeiWeiJun
 * @description WrapperVSString
 */
public class WrapperVSString {
    public static void main(String[] args) {
        Integer i = 100;
        String str1 = i + "";
        String str2 = i.toString();
        String str3 = String.valueOf(i);

        String str4 = "1234";
        Integer i2 = Integer.parseInt(str4);
        Integer i3 = new Integer(str4);
    }
}
