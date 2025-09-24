package com.design_patterns.singletonPattern;

public class Singleton {
    
    public static Singleton instance;
    
    private Singleton() {}
    
    // synchronized is for thread synchronization - only 1 thread can execute

    public static synchronized Singleton getInstance(){
        if (instance == null){
            instance = new Singleton();
        }
        return instance;
    }
}
