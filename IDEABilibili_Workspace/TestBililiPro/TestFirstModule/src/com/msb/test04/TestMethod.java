package com.msb.test04;

public class TestMethod {
    //提取一个方法，功能：将两个整数求和：----》方法的声明（定义）
    public static int addNum(int num1,int num2){
       //求和：
       int sum = num1 + num2;
       return sum;
    }
    public static void addNum(int num1,int num2,int num3){
        //求和：
        int sum = num1 + num2 + num3;
        System.out.println(sum);
    }
    public static void main(String[] args) {
        //10,20---》方法的调用（使用）
        int a = addNum(10,20);
        System.out.println(a);

        //30,50
        int b = addNum(30,50);
        System.out.println(b);

        //40,82
        System.out.println(addNum(40,82));

        //10,20,30
        addNum(10,20,30);
    }
    /*
    1.方法的作用：提高代码的复用性，写一次，你需要的时候直接去调用即可。
    2.细节：
    public static 方法的修饰符
    int 方法的返回值类型-》方法的返回值对应的数据类型
    addNum 见名知意
    int num1,int num2 形式参数列表（形参） -》个数，类型按照实际需求去定义即可
    10,20 实际参数（实参）
    return sum; 方法的最后一行可以有方法的返回值，返回值前需要加return+方法的返回值
    如果方法没有返回值，那么我们可以在方法的声明处直接使用void来操作
    方法是否需要返回值按照实际需求来走。
    3.方法的重载：
    方法的重载只和方法名、形参列表有关，与其它无关。
    要求：方法名必须相同，形参列表必须不同（类型不同，顺序不同，个数不同）

     */
}
