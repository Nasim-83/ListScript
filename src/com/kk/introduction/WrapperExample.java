package com.kk.introduction;

import static java.util.Collections.swap;

public class WrapperExample {

    public static void main(String[] args) {


//        int a = 10;
//        int b = 20;
//
////swap(a,b);
//        Integer num = 45;
//        Integer num2=60;
//        swap(num,num2);
A aaa=new A("hhhh");

        System.out.println(aaa.name.toString());


    }

}

class  A{
    final int num=10;
    String name;

    public A(String naam) {

        this.name=naam;


    }
}
