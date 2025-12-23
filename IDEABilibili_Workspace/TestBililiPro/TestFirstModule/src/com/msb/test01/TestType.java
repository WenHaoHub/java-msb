package com.msb.test01;

public class TestType {
    public static void main(String[] args) {
        //基本数据类型：
        //【1】整数类型
        byte a = 18;//表数范围：-128~127
        short b = 20000;//表数范围：正负三万
        int c = 1000000;//表数范围：正负21亿
        long d = 12345678910L;//表数范围：很大很大,如果表示的数的范围超过int类型表数范围就需要加L

        //【2】浮点类型：
        float e = 3.14f;//如果用float类型表示一个小数，后面必须加上f
        double f = 3.14;

        //【3】字符型：
        char g = 'a';//单引号引起来的单个字符
        System.out.println("nihao..");//后续学习的字符串是多个单个字符拼接的

        //【4】布尔类型
        boolean flag = true;//布尔值只有两个：true、false
    }
}
