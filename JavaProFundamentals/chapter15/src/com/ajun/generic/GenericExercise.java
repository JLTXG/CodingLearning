package com.ajun.generic;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * @author LeiWeiJun
 * @description
 */
@SuppressWarnings("all")
public class GenericExercise {
    public static void main(String[] args) {
        HashSet<Student> studentHashSet = new HashSet<>();
        studentHashSet.add(new Student("Lei", 18));
        studentHashSet.add(new Student("Lee", 19));
        studentHashSet.add(new Student("Jack", 20));

        for (Student student : studentHashSet) {
            System.out.println(student.getName() + "-" + student.getAge());
            System.out.println("toString: " + student);
        }

        System.out.println("=======================================================================");

        HashMap<Integer, Student> studentHashMap = new HashMap<>();
        studentHashMap.put(1, new Student("Lei", 18));
        studentHashMap.put(2, new Student("Jack", 25));
        studentHashMap.put(3, new Student("Jhon", 29));

        Set<Map.Entry<Integer, Student>> entries = studentHashMap.entrySet();
        for (Map.Entry<Integer, Student> inEntry : entries) {
            Student student = inEntry.getValue();
            System.out.println(inEntry.getKey() + "-" + student.getName() + "-" + student.getAge());
        }

    }
}

class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
