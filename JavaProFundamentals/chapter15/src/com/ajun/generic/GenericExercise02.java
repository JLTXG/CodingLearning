package com.ajun.generic;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * @author LeiWeiJun
 * @description
 */
@SuppressWarnings("all")
public class GenericExercise02 {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Lei", 895422471.99999, new MyDate(2004,3,1)));
        employees.add(new Employee("Jack", 99999, new MyDate(2000,6,13)));
        employees.add(new Employee("Bob", 8951, new MyDate(2002,8,19)));
        employees.add(new Employee("Bob", 8951, new MyDate(2000,12,9)));

        System.out.println("Employees = " + employees);

        employees.sort(new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                if (!(o1 instanceof Employee && o2 instanceof Employee)) {
                    System.out.println("类型不匹配。。。");
                    return 0;
                }
                // 按名字进行比较
                int compare = o1.getName().compareTo(o2.getName());
                if (compare != 0) {
                    return compare;
                }

                //下面是对birthday的比较，因此，我们最好把这个比较，放在MyDate类完成
                return o1.getBirthday().compareTo(o2.getBirthday());
                // 按年龄进行比较
                // 年
//                int yearMinus = o1.getBirthday().getYear() - o2.getBirthday().getYear();
//                if (yearMinus != 0) {
//                    return yearMinus;
//                }
//                // 月
//                int monthMinus = o1.getBirthday().getMonth() - o2.getBirthday().getMonth();
//                if (monthMinus != 0) {
//                    return monthMinus;
//                }
//                // 日
//                return o1.getBirthday().getDay() - o2.getBirthday().getDay();
            }
        });

        System.out.println("==========================排序后===========================");
        System.out.println("Employees = " + employees);
    }
}

//class Employee {
//    private String name;
//    private double salary;
//    private MyDate birthday;
//
//    public Employee(String name, double salary, MyDate birthday) {
//        this.name = name;
//        this.salary = salary;
//        this.birthday = birthday;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public double getSalary() {
//        return salary;
//    }
//
//    public void setSalary(double salary) {
//        this.salary = salary;
//    }
//
//    public MyDate getBirthday() {
//        return birthday;
//    }
//
//    public void setBirthday(MyDate birthday) {
//        this.birthday = birthday;
//    }
//
//    @Override
//    public String toString() {
//        return "Employee{" +
//                "name='" + name + '\'' +
//                ", salary=" + salary +
//                ", birthday=" + birthday +
//                '}';
//    }
//}
//
//class MyDate {
//    private int year;
//    private int month;
//    private int day;
//
//    public MyDate(int year, int month, int day) {
//        this.year = year;
//        this.month = month;
//        this.day = day;
//    }
//
//    public int getYear() {
//        return year;
//    }
//
//    public void setYear(int year) {
//        this.year = year;
//    }
//
//    public int getMonth() {
//        return month;
//    }
//
//    public void setMonth(int month) {
//        this.month = month;
//    }
//
//    public int getDay() {
//        return day;
//    }
//
//    public void setDay(int day) {
//        this.day = day;
//    }
//
//    @Override
//    public String toString() {
//        return "MyDate{" +
//                "year=" + year +
//                ", month=" + month +
//                ", day=" + day +
//                '}';
//    }
//}
