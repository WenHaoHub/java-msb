package com.msb.test02;

public class TestIf03 {
    public static void main(String[] args) {
        //需求：判断学生成绩的等级：
        //给定学生的成绩：
        int score = 71;
        //判定：
        //单分支结构解决问题：
//        if(score > 90){
//            System.out.println("该学生的成绩等级是：A级");
//        }
//        if(score >= 80 && score <= 90){
//            System.out.println("该学生的成绩等级是：B级");
//        }
//        if(score >= 70 && score < 80){
//            System.out.println("该学生的成绩等级是：C级");
//        }
        //多分支结构解决问题：
        if(score > 90){
            System.out.println("该学生的成绩等级是：A级");
        }else if(score >= 80){//隐藏条件：score <= 90
            System.out.println("该学生的成绩等级是：B级");
        }else if(score >= 70){//隐藏条件：score < 80
            System.out.println("该学生的成绩等级是：C级");
        }else if(score >= 60){//隐藏条件：score < 70
            System.out.println("该学生的成绩等级是：D级");
        }else{//隐藏条件：score<60 --> else最后一个分支相当于“兜底”的功能，上面分支都不走，就会走最后一个分支
            System.out.println("该学生的成绩等级是：E级");
        }
    }
}
