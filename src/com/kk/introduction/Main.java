package com.kk.introduction;

import java.util.Arrays;

public class Main {


    public static void main(String[] args) {




       /* Student student =new Student();
        student.rollno=223;
        student.name="nasim";*/
//        student.marks=56.89f;
//        student.salary=444;--> can not do like this as salary not availble in salry class
Student shainas=new Student();
shainas.greeting();
shainas.change("hiiiii");


Student one =new Student();
        one.name="something";
Student two=one;

        System.out.println("one and two"+two.name);

//        System.out.println(student.rollno);
//        System.out.println(student.name);
//        System.out.println(student.marks);

//        Student student1=new Student(1,"ddd",656f);
//        System.out.println(student1.toString());


    }




}
class  Student{

    int rollno;
    String name;
    float marks=90f;
    void greeting()
    {
        System.out.println("my name is "+this.name);
    }
    public Student() {

        this.rollno=223;
        this.name="nasim";

    }

    void change(String newname){
name=newname;
        System.out.println(name);
    }

    public Student(int i, String ddd, float v) {
    }
}
