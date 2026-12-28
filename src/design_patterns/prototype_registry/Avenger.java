package design_patterns.prototype_registry;

public class Avenger implements Prototype<Avenger> {
    
    String name;
    int power;
    String planet;
    String teamName;

    public Avenger() {
    }

    public Avenger(String name, int power, String planet, String teamName) {
        this.name = name;
        this.power = power;
        this.planet = planet;
        this.teamName = teamName;
    }

    // deep copy constructor
    public Avenger(Avenger avenger) {
        this.name = avenger.name;
        this.power = avenger.power;
        this.planet = avenger.planet;
        this.teamName = avenger.teamName;
    }

    @Override
    public Avenger clone() {
        return new Avenger(this);
    }

}
