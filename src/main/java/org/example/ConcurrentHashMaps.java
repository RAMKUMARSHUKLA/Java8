package org.example;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMaps{
    ConcurrentHashMap<String,Integer> map=new ConcurrentHashMap<>();
    Thread t1=new Thread(()->{
        map.put("Alice",1);
    });
    Thread t2=new Thread(()->{
        map.put("Bob",2);
    });

    public ConcurrentHashMaps(){
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(map);
    }
}
