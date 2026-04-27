public class Main {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.brand = "Toyota";
        myCar.year = 2023;
        myCar.color = "Midnight Blue";
        myCar.trunkCapacity = 450;

        System.out.println("=== Vehicle Information ===");
        System.out.println("Brand: " + myCar.brand);
        System.out.println("Year: " + myCar.year);
        System.out.println("Color: " + myCar.color);
        System.out.println("Trunk Capacity: " + myCar.trunkCapacity + "L");
        System.out.println();

        System.out.println("=== Vehicle Actions ===");
        myCar.startEngine();
        myCar.honk();
        myCar.openTrunk();
        myCar.stopEngine();
    }
}
