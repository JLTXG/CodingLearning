package com.ajun.homework;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * @author LeiWeiJun
 * @description
 */
@SuppressWarnings("all")
public class Homework01 {
    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new News("新闻一：新冠确诊病例超千万，数百万印度教信徒赴恒河“圣浴”引民众担忧", "xxxxxxxxxx"));
        arrayList.add(new News("新闻二：男子突然想起2个月前钓的鱼还在网兜里，捞起一看赶紧放生", "xxxxxxxxxx"));

        int size = arrayList.size();

        for (int i = size - 1; i >= 0; i--) {
            News flag = (News) arrayList.get(i);
            if (flag.getTitle().length() > 15) {
                System.out.println(flag.getTitle().substring(0, 15) + "...");
            } else {
                System.out.println(flag.getTitle());
            }
        }

    }
}

class News {
    public String title;
    public String text;

    public News(String title, String text) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "\nNews{" +
                "title='" + title +
                '}';
    }
}
