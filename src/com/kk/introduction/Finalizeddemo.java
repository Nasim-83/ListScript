package com.kk.introduction;

public class Finalizeddemo {


    public static void main(String[] args) {

        Demo obj=new Demo();

        for(int i=0;i<=1000000000;i++)
        {
            obj=new Demo();
//            System.out.println("object created");
        }
    }
}

class Demo
{

    Demo(){

    }
    void Finalize()
    {
        System.out.println("object destoried");
    }

}
