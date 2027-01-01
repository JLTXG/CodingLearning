package com.ajun.homework;

import java.util.*;

/**
 * @author LeiWeiJun
 * @description
 */
public class DAO<T> {
    private Map<String, T> map = new HashMap<>();

    public void save(String id, T entity) {
        map.put(id, entity);
    }

    public T get(String id) {
        return map.get(id);
    }

    public void update(String id, T entity) {
        map.put(id, entity);
    }

    public List<T> list() {
        // 报错：
        // map.values() 的运行时类型是 HashMap$Values（HashMap 的内部类），
        // 它只实现了 Collection 接口，并没有实现 List 接口。
        // 强转 (List<T>) 编译期能通过（泛型擦除 + 编译器无法确定实际运行时类型），
        // 但运行时 JVM 会执行 checkcast 检查，发现该对象不是 List 的实例，于是抛出：
        // java.lang.ClassCastException:
        // class java.util.HashMap$Values cannot be cast to class java.util.List

//        return (List<T>) map.values();

        // 正确写法：
        return new ArrayList<>(map.values());
        // ArrayList(Collection<? extends E>) 构造器接收 Collection<T>（map.values() 天然满足），
        // 内部把元素拷贝进一个新数组，返回真正的 ArrayList 实例（实现了 List），不再依赖强制转换。
    }

    public void delete(String id) {
        map.remove(id);
    }
}
