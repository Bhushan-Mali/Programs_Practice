package Inheritance;

public class ChildClass extends ParentClass {

    ChildClass(){       // child class constructor
        super();        // call to parent class constructor. must be first statement in child class constructor
    }

    public void meow(){
        System.out.println("Cat says meow meow..");
    }

}
