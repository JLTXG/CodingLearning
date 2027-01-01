package com.ajun.homework;

import org.junit.jupiter.api.Test;

import java.util.List;

/**
 * @author LeiWeiJun
 * @description
 */
public class Homework01 {
    public static void main(String[] args) {

    }

    @Test
    public void test() {
        DAO<User> userDAO = new DAO<>();
        userDAO.save("1", new User(1, 18, "Lei"));
        userDAO.save("2", new User(2, 28, "Lee"));
        userDAO.save("3", new User(3, 38, "Bob"));

        List<User> list = userDAO.list();
        System.out.println("list = " + list);

        userDAO.update("3", new User(3, 29, "Joe"));
        userDAO.save("4", new User(4, 27, "Tom"));
        userDAO.delete("2");
        System.out.println("========================修改后=========================");
        list = userDAO.list();
        System.out.println("list = " + list);

        System.out.println("1 - " + userDAO.get("1"));
    }
}
