package design_patterns.prototype_registry;

public class Thor extends Avenger implements Prototype<Avenger> {
    String hammer;
    
    public Thor() {
    }

    public Thor(String name, int power, String planet, String teamName, String hammer) {
        super(name, power, planet, teamName);
        this.hammer = hammer;
    }

    public Thor(Thor thor) {
        super(thor.name, thor.power, thor.planet, thor.teamName);
        this.hammer = thor.hammer;
    }

    @Override
    public Thor clone() {
        return new Thor(this);
    }
}
