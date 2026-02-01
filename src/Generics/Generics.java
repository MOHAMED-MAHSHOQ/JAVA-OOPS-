package Generics;

public class Generics<E> {
    private E obj;
    Generics(E obj){
        this.obj = obj;
        this.display();
    }
    void display(){
        System.out.println("The obj  "+this.obj);
    }

}
