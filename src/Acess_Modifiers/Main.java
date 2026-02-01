package Acess_Modifiers;

public class Main {
    public static void main(String[] args) {
//        Claass obj = new Claass();
//        obj.num=52;
//        obj.name="mee";
//        obj.display();
//
//        Claass sc = new SubClass();
//        sc.display();

        ObjectDemo od=new ObjectDemo(5,10);
        ObjectDemo od2=new ObjectDemo(5,12);
        System.out.println(od.equals(od2));
        System.out.println(od);
        System.out.println(od2.getClass());






    }
}
