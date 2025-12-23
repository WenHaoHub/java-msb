package com.msb.test06;

public class Person2 {
    String name;
    int age;
    //构造器的快速添加快捷键：alt+insert ->构造器-> 选择属性
    public Person2() {
    }

    public Person2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Person2(String name) {
        this.name = name;
    }
}
