package com.msb.test07;

public class Girl {
    //属性：
    private int age;
    //给age提供一个赋值方法：
    public void shezhiAge(int age){
        if(age > 30){
            this.age = 18;
        }else{
            this.age = age;
        }
    }
    //给age提供一个读取值的方法：
    public int duquAge(){
        return age;
    }
}
