package com.msb.test06;

/**
 * 人类
 */
public class Person {
    //特性-属性-名词（只定义和业务逻辑相关的代码）
    String name;//姓名
    int age;//年龄
    double height;//身高

    //行为-方法-动词（只定义和业务逻辑相关的代码）
    //定义一个学习的方法：
    public void study(){
        System.out.println("青，取之于蓝而青于蓝，冰，水为之而寒于水。");
    }

    //显式编写空构造器：
    public Person(){
        System.out.println("调用空构造器");
    }
    //构造器的参数名字，如果和属性名字重名，就会发生就近原则
    //如果重名，你想要给属性赋值，那么就在想要表达属性的变量前加上this.来修饰
    public Person(int age,String name,double height){
        this.age = age;
        this.name = name;
        this.height = height;
    }

}
