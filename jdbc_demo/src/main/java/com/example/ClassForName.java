package com.example;

//Class.forname is used to load the class without creating an object 
public class ClassForName {
    public static void main(String[] args) throws ClassNotFoundException {
        // Demo obj = new Demo();

        try {

            Class.forName("com.example.Demo"); // loaded the class Demo wihtout creating its object ... hence instance
                                               // block is not called
        } catch (ClassNotFoundException cnf) {
            // cnf.printStackTrace();
            Demo bb = new Demo();
        }
    }
}

class Demo {
    static {
        System.out.println("static");
    }
    {
        System.out.println("instance");
    }
}
