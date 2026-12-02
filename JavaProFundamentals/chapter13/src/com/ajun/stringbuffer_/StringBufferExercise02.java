package com.ajun.stringbuffer_;

import java.util.Scanner;

/**
 * @author LeiWeiJun
 * @description StringBufferExercise02
 */
public class StringBufferExercise02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("输入字符串数字，带小数点：");
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(scanner.next());
        for (int i = stringBuffer.lastIndexOf(".") - 3; i > 0; i -= 3) {
            stringBuffer = stringBuffer.insert(i, ",");
        }
        System.out.println("最终转换为：" + stringBuffer);
    }
}
