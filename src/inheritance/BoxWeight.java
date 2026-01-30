package inheritance;

public class BoxWeight extends Box{
    double weight;
    BoxWeight(){
        super();
        this.weight=-1.0;
    }
    BoxWeight(double side,double weight){
        super(side);
        this.weight=weight;
    }
    BoxWeight(double l,double h,double w,double weight){
        super(l,h,w);
        this.weight=weight;
    }
    BoxWeight(BoxWeight prevobj)
    {
        super(prevobj);
        this.weight=prevobj.weight;
    }

}
