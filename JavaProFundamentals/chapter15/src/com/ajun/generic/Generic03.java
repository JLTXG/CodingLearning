package com.ajun.generic;

/**
 * @author LeiWeiJun
 * @description
 */
@SuppressWarnings("all")
public class Generic03 {
    public static void main(String[] args) {
        Person<String> stringPerson = new Person<String>("HaHa");
        System.out.println(stringPerson.test());
        stringPerson.f();

        Person<Integer> integerPerson = new Person<Integer>(1);
        System.out.println(integerPerson.test());
        integerPerson.f();
    }
}

class Person<E> {
    E flag;

    public Person(E flag) {
        this.flag = flag;
    }

    public E test() {
        return flag;
    }

    public void f() {
        System.out.println(flag.getClass());
    }
}
