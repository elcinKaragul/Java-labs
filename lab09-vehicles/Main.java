public class Main {
    public static void main(String[] args) {

        
        Vehicle[] truckList = new Vehicle[2];
        truckList[0] = new Truck("TruckObject1", 20);
        truckList[1] = new Truck("TruckObject2", 10);

        for (Vehicle v : truckList) {
            v.move();
            v.stop();

            if (v instanceof Truck) {
                ((Truck) v).honk();
            }
        }

       
        Vehicle[] bikeList = new Vehicle[2];
        bikeList[0] = new Motorbike("MotorbikeObject1", 50);
        bikeList[1] = new Motorbike("MotorbikeObject2", 40);

        for (Vehicle v : bikeList) {
            v.move();
            v.stop();

            if (v instanceof Motorbike) {
                ((Motorbike) v).honk();
            }
        }
    }
}
