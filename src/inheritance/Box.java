package inheritance;

public class Box {
    double l;
    double h;
    double w;

     Box(){
         super();
        l =-1;
        h=-1;
        w=-1;

    }
    Box(double side){
        this.l=side;
        this.h=side;
        this.w=side;
    }
    Box(double l, double h, double w){
        this.l=l;
        this.h=h;
        this.w=w;
    }
    Box(Box oldobj){
         this.l=oldobj.l;
         this.h=oldobj.h;
         this.w=oldobj.w;
    }
//    void display(){
//        System.out.println(l+" "+h+" "+w+" ");
//        System.out.println("happy");
//    }
}
