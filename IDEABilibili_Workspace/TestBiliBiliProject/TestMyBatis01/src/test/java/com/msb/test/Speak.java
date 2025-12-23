package com.msb.test;
public interface Speak {//接口
    /*
    常量:
    它的数值不能改变，一旦给定了值以后就不能更改。
    接口中的常量前面的修饰符：public static final
    如果在接口中，可以省略public static final
    约定俗成的规定，一般定义常量的时候，名字全部大写
     */
    /*public static final */int AGE = 18;
    /*
    抽象方法
    在接口中，public abstract可以省略
     */
    /*public abstract */void say();

}
