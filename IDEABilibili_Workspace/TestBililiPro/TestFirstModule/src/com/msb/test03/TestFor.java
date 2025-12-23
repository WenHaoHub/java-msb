package com.msb.test03;

public class TestFor {
    public static void main(String[] args) {
        //功能：求和：1+2+3+4+5:

        int sum = 0;
        for(int num = 1;num <=5;num++){//(条件初始化;条件判断;迭代)
            sum += num;//循环体
        }

        //输出和：
        System.out.println("和：" +sum);
    }
}
