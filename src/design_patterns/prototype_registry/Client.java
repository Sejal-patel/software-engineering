package design_patterns.prototype_registry;

public class Client {

    // public static Avenger saveEarth(Avenger avenger) {

    //     Avenger copy = null;

    //     if (avenger instanceof Avenger) {
    //         copy = new Avenger();
    //     }
    //     else if (avenger instanceof IronMan) {
    //         copy = new IronMan((IronMan) avenger);
    //     } else if (avenger instanceof Thor) {
    //         copy = new Thor((Thor) avenger);
    //     }
    //     return copy;

    // }

    public static void saveEarth(Avenger avenger) {
        Avenger copy = avenger.clone();
    }

    public static void main(String[] args) {

        Avenger avenger = new Avenger("Base Avenger", 98, "Earth", "Avengers");

        // 1. copy avenger object using field assignment
        Avenger copyAvenger = new Avenger();
        copyAvenger.name = avenger.name;
        copyAvenger.power = avenger.power;
        copyAvenger.planet = avenger.planet;
        copyAvenger.teamName = avenger.teamName;

        // 2. copy avenger object using copy constructor
        IronMan ironMan = new IronMan("Iron Man", 98, "Earth", "Avengers", "Jarvis");
        Thor thor = new Thor("Thor", 99, "Asgard", "Avengers", "Mjolnir");


        saveEarth(avenger);
        saveEarth(ironMan);
        saveEarth(thor);

        



    }
}
