package OOps;
class a{
    private static a obj;
   private  a(){
    }
    public static a getInstance(){
        if(obj==null){
            obj = new a();
        }

            return obj;
    }
    public void happy(){
        System.out.println("bappy");
    }
}
public class Singleton {
    public static void main(String[] args) {
        a obj = a.getInstance();
        System.out.println(obj);
        obj.happy();

    }
}
