public class Car extends Vehicle {
    int trunkCapacity;
    String color;

    void honk() {
        System.out.println("Honking: Beep! Beep!");
    }

    void openTrunk() {
        System.out.println("Trunk opened. Capacity: " + trunkCapacity + " liters");
    }
}
