package org.example;

public class Singleton {
    private static Singleton instance=new Singleton();

    private Singleton(){};

    //getter fir private field
    public static Singleton getInstance(){
        return instance;
    }
}
