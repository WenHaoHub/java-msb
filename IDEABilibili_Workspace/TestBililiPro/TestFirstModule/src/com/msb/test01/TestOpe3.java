package com.msb.test01;

public class TestOpe3 {
    public static void main(String[] args) {
        //关系运算符 == ,最终的结果是布尔值：要么true要么false
        System.out.println(5 == 6);
        System.out.println(5 == 5);

        //逻辑运算符：逻辑运算符左右连接的是布尔值
        //&&与逻辑：如果两个操作数都是true，那么结果是true，只要有一个操作数是false，那么结果一定是false
        System.out.println(true&&false);
        System.out.println(true&&true);
        System.out.println(false&&false);
        System.out.println(false&&true);
        //||或逻辑：如果两个操作数都是false，那么结果是false，只要有一个操作数是true，那么结果就是true
        System.out.println(true||false);
        System.out.println(true||true);
        System.out.println(false||false);
        System.out.println(false||true);
    }
}
