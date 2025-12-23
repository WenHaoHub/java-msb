package com.msb.test03;

public class TestWhile {
    public static void main(String[] args) {
        //功能：求和：1+2+3+4+5:
        //定义变量：
        int num = 1;//【1】条件初始化
        //定义一个变量用来接收和：
        int sum = 0;

        while(num <=5){//如果表达式结果是true，那么就变成死循环  【2】条件判断
            sum += num;//【3】循环体
            num++;//【4】迭代
        }

        //输出和：
        System.out.println("和：" +sum);
    }
}
