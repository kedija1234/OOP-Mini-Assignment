# OOP Inheritance Mini Project - Vehicle System

hey so this is just a small java project i made for my oop assignment. i decided to go with a vehicle theme bc i thought it wud be something different from the usual animal examples everyone uses. so basicaly i have this Vehicle class as the parent and then Car extends from it. the Vehicle has like brand and year as its fields and then some methods for starting and stoping the engine. then the Car class gets all that stuff for free just by using extends which is pretty cool, and then i added some extra stuff specific to cars like the trunk capacity and color. also added honk and openTrunk methods cuz why not. 

in the Main class i just made a Car object and set all the properties like brand = "Toyota", year = 2023, color = "Midnight Blue" and trunkCapacity = 450. then i just called all the methods to show that the car can do both the parent methods (startEngine, stopEngine) and its own methods (honk, openTrunk). it actually worked which was a nice surprise haha.

heres what the output looks like when u run it:

=== Vehicle Information ===
Brand: Toyota
Year: 2023
Color: Midnight Blue
Trunk Capacity: 450L

=== Vehicle Actions ===
Engine starting... Vroom!
Honking: Beep! Beep!
Trunk opened. Capacity: 450 liters
Engine shutting down...

so yeah this project helped me understand how inheritance actually works in java. like before i was kinda confused about what the child actually gets from the parent but now its clear that u get all the fields and methods without rewriting them. the main thing i learned is how to use extends properly and how to tell whats coming from the parent vs what i added in the child class. also got better at compiling multiple java files together which was annoying at first but now i get it. oh and i used Java JDK 21 for this btw.
