public class PassByRefOrVal {
    public static void main(String[] args) {
        //create car object
        Car car = new Car();
        car.brand = "BMW";
        car.HP = 200;
        System.out.println(car.brand + " - " + car.HP);

        //invoke method to change attributes
        changeCarHP(car);
        System.out.println("Car properties: " + car.brand + " - " + car.HP);
    }

    private static void changeCarHP(Car carHonda) {
        carHonda = new Car();
        carHonda.brand = "Honda";
        carHonda.HP = 300;

        //a = 20
        //car = carHonda;
    }


}


class Car{
    public int HP;
    public String brand;
}