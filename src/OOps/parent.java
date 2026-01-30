package OOps;

class parent {
    static int years;
    static int salaray;

    static {
        salaray = 20;
        years = 50;
    }
    parent(int total){
        System.out.println(total);
        System.out.println("habbibi");
    }
}
class child extends parent {
    int total=20;
    child(){
        super(20021);
        System.out.println("bibii");
    }
  public void printing(){
        total=salaray+years;
        System.out.println(total);
    }
}