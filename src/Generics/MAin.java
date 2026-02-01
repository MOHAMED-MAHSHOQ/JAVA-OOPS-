package Generics;

public class MAin {
    public static void main(String[] args) {
//        Generics<Integer> g = new Generics<>(3);
        CustomArrayList<Integer> list = new CustomArrayList<Integer>();
        list.add(9);
        System.out.println(list);
        Integer oc = list.remove();
        System.out.println(oc);
        list.add(10);
        System.out.println(list);
    }
}
