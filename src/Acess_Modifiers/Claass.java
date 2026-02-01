package Acess_Modifiers;

public class Claass {
    int  num;
    String name;

    protected Claass(){
        num=2;
        name="hello";
        System.out.println(name+num);
    }
    public void display(){
        System.out.println(name+num);
    }
}
