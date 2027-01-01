package com.ajun.customgeneric;

/**
 * @author LeiWeiJun
 * @description
 */
public class CustomInterfaceGeneric01 {
    public static void main(String[] args) {

    }
}

interface AAA extends IUsb1<Integer, Double> {

}

interface IUsb1<U, R> {

    int n = 10;
    //U name; 不能这样使用

    //普通方法中，可以使用接口泛型
    R get(U u);

    void hi(R r);

    void run(R r1, R r2, U u1, U u2);

    //在jdk8 中，可以在接口中，使用默认方法, 也是可以使用泛型
    default R method(U u) {
        return null;
    }
}
