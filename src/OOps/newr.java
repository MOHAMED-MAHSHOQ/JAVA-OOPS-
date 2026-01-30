package OOps;
class Car{
    String carname;
    String fuel;
    Car(String carname, String fuel){
        this.carname = carname;
        this.fuel=fuel;
    }
    class engine{
        String speed;
        String saySpeed(){
            if(Car.this.fuel.equals("petrol")){
                System.out.println("For Petrol speed is");
                this.speed = "125km/hr";
            }
            else{
                System.out.println("For disel");
                this.speed = "185km/hr";
            }
            return this.speed;
        }
    }
}
public class newr {
    public static void main(String[] args) {
        Car c = new Car("benz","diesal");
        Car.engine e = c.new engine();
        System.out.println(e.saySpeed());
    }
}
