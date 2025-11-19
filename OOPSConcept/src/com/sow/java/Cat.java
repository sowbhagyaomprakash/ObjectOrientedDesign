package com.sow.java;

@VeryImportant
public class Cat {
    private String name;
    private int age ;

    public Cat(String name){
        this.name = name;
    }

    public void meow(){
        System.out.println("Meow!!!!");
    }
    @RunImmediately(time = 2)
    public void eat(){
        System.out.println("Munch!!!!");
    }

}
