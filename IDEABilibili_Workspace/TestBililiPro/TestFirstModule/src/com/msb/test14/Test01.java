package com.msb.test14;

import java.io.*;

/*
功能：读取文件的内容：
 */
public class Test01 {
    public static void main(String[] args) throws IOException {
        //对文件进行操作，必须将文件封装为具体的File类的对象：
        File f = new File("d:\\test.txt");
        //"管子"=流=输入字符流 (将这个管子怼到文件上-管子和文件结合)
        FileReader fr = new FileReader(f);
        //开始动作 - “吸”
//        int n1 = fr.read();
//        System.out.println(n1);
//        int n2 = fr.read();
//        System.out.println(n2);
//        int n3 = fr.read();
//        System.out.println(n3);
//        int n4 = fr.read();
//        System.out.println(n4);
//        int n5 = fr.read();
//        System.out.println(n5);
//        int n6 = fr.read();
//        System.out.println(n6);
//        int n7 = fr.read();
//        System.out.println(n7);
        int n = fr.read();
        while(n != -1){//什么时候n的结果是-1那么循环就停止了
            System.out.println(n);
            n = fr.read();
        }
        //流关闭操作：
        fr.close();

    }
}
