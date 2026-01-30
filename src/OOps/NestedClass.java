package OOps;
class cpu{
    double price;
    cpu(double price){
        this.price=price;
    }

     class processor{
        static double price;
        String manufacturer;
        static{
            price = 66.7;
        }
        double getchache(){
            System.out.println(cpu.this.price+" inner class");
            return 4.5;
        }
    }
    protected class RAM{

        // members of protected nested class
        double memory;
        String manufacturer;

        double getClockSpeed(){
            return 5.5;
        }
}}
public class NestedClass {
    public static void main(String[] args) {
        cpu c = new cpu(8.9);
        System.out.println(c.price);
        cpu.processor p = c.new processor();
        System.out.println(p.getchache());
    }
}
