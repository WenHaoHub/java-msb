package com.msb.test09;

public class Cat extends Animal{
    public void shout(){//子类shout方法对父类shout方法不满意，相当于进行了方法的重写
        System.out.println("猫-喵喵叫");
    }
    //挠人：
    public void scratch(){
        System.out.println("猫-可以挠人-比较调皮");
    }
}
