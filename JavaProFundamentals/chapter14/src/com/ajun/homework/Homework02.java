package com.ajun.homework;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * @author LeiWeiJun
 * @description
 */
@SuppressWarnings("all")
public class Homework02 {
    public static void main(String[] args) {
        Car car = new Car("宝马", 400000);
        Car car1 = new Car("宾利", 5000000);
        ArrayList arrayList = new ArrayList();
        arrayList.add(car);
        arrayList.add(car1);
        arrayList.add(car);
        arrayList.add(car1);
        arrayList.add(car);
        arrayList.add(car1);
        arrayList.remove(car);
        System.out.println(arrayList);
        System.out.println("是否存在car = " + arrayList.contains(car));
        System.out.println("size = " + arrayList.size());
        System.out.println("是否为空：" + arrayList.isEmpty());
//        arrayList.clear();
        ArrayList arrayList1 = new ArrayList();
        arrayList1.add(new Car("比亚迪", 10000));
        arrayList1.add(new Car("比亚迪", 10000));
        arrayList1.add(new Car("比亚迪", 10000));
        arrayList1.add(new Car("比亚迪", 10000));
        arrayList.addAll(arrayList1);
        System.out.println("是否存在arrayList1：" + arrayList.containsAll(arrayList1));
//        arrayList.removeAll(arrayList1);

        System.out.println("===============================增强For====================================");
        for (Object object : arrayList) {
            Car temp = (Car) object;
            System.out.println(temp);
        }

        System.out.println("===============================Iterator====================================");
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            Car next = (Car) iterator.next();
            System.out.println(next);
        }

    }
}

class Car {
    public String name;
    public double price;

    public Car(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "\nCar{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
