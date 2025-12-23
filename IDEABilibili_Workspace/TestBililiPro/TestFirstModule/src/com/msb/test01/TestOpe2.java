package com.msb.test01;

public class TestOpe2 {
    public static void main(String[] args) {
        //赋值运算符 =  作用：将等号右侧的值赋给等号左侧
        int num1 = 10;
        int num2 = 20;
        int num3 = 10 + 30;

        //求和：（使用扩展赋值运算符）
        int sum = 0;
        sum += num1;//sum = sum + num1; 利用扩展赋值运算符代码简单，利用普通方式可读性强
        sum += num2;//sum = sum + num2;
        sum += num3;//sum = sum + num3;

        System.out.println("和：" + sum);

    }
}
