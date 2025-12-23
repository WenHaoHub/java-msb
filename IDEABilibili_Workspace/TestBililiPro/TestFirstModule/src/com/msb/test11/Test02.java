package com.msb.test11;

public class Test02 {
    public static void main(String[] args) {
        try {
            devide();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    //提取一个方法：两个数相除操作：
    public static void devide() throws Exception {
        int num1 = 12;
        int num2 = 0;
        if(num2 == 0){//除数是0
            //人为制造异常
//            try {
//                throw new Exception();
//            } catch (Exception e) {
//                System.out.println("这里异常我自己处理了-try-catch进行处理的");
//            }

            throw new Exception();
        }else{
            System.out.println("两个数的商是：" + num1/num2);
        }

    }
}
