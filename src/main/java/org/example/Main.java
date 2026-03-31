package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Singleton s1=Singleton.getInstance();
        Singleton s2=Singleton.getInstance();
        System.out.println(s1.equals(s2));
        new Threads().start();
        RunnableThread rnThread=new RunnableThread();
        Thread th=new Thread(rnThread);
        th.start();
        ConcurrentHashMaps mp=new ConcurrentHashMaps();
    }
}