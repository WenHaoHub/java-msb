package com.msb.test05;

public class TestArray {
    public static void main(String[] args) {
        //数组的声明：以int类型数组为案例：
        int[] arr;//定义一个int类型的数组，名字是arr
        //数组的创建：
        arr = new int[4];//在创建的时候要给定数组的长度，创建一个长度为4的int类型的数组
        //int[] arr = new int[4];合成一句话  底层默认长度为4的空间中，每个元素有默认值：0
        //数组的赋值：
        arr[0] = 15;
        arr[1] = 91;
        arr[2] = 47;
        arr[3] = 62;
        //arr[4] = 10;报错
        //数组的使用：
        System.out.println(arr[3]);
        System.out.println(arr[0] + 30);
        //System.out.println(arr[4]);
        //数组的遍历（查看数组中的每一个元素）
        System.out.println("数组的查看：最简单粗暴的查看方式：");
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println("数组的查看：for循环方式：");
        for (int i = 0;i <= 3;i++){//i:代表元素的索引
            System.out.println("第" + (i + 1) +"个元素为：" + arr[i]);
        }
        System.out.println("数组的查看：增强for循环方式：");
        for(int num:arr){//对arr数组进行遍历，遍历出来的每一个元素用num变量接收
            System.out.println(num);//每次循环输出num的数值
        }
        /*
        for循环和增强for循环区别：
         for循环 可以涉及与索引相关的操作，增强for循环不可以
         但是增强for循环，代码简单
         */
    }
}
