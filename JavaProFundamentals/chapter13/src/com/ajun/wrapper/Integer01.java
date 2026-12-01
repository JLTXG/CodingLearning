package com.ajun.wrapper;

/**
 * @author LeiWeiJun
 * @description Integer01-装箱和拆箱
 */
public class Integer01 {
    public static void main(String[] args) {
        // 手动装箱
        int n1 = 100;
//        Integer i = new Integer(n1);
        Integer integer = Integer.valueOf(n1);

        // 手动拆箱
        int i = integer.intValue();

        //jdk5后，就可以自动装箱和自动拆箱
        int n2 = 200;
        //自动装箱 int->Integer
        Integer integer2 = n2; //底层使用的是 Integer.valueOf(n2)
        //自动拆箱 Integer->int
        int n3 = integer2; //底层仍然使用的是 intValue()方法
    }
}
