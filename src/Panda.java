/**
 * @author Aurellia Yemima Tomy
 */
public class Panda {
    private String name;
    private Integer strength;
    private Integer agility;
    private Integer energy;

    public Panda(String name) {
        setName(name);
        setStrength(0);
        setAgility(0);
        setEnergy(0);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getStrength() {
        return strength;
    }

    public void setStrength(Integer strength) {
        this.strength = strength;
    }

    public Integer getAgility() {
        return agility;
    }

    public void setAgility(Integer agility) {
        this.agility = agility;
    }

    public Integer getEnergy() {
        return energy;
    }

    public void setEnergy(Integer energy) {
        this.energy = energy;
    }

    public void training(Crane crane) {
        crane.sparring(this);
    }

    public void training(Grasshoper grasshoper){
        grasshoper.sparring(this);
    }

    public void training(Tiger tiger){
        tiger.sparring(this);
    }

    public void training(Snake snake){
        snake.sparring(this);
    }

    public void training(Monkey mongkey){
        mongkey.sparring(this);
    }

    public void training(Turtle turtle){
        turtle.sparring(this);
    }
    public void showMyStatus() {
        System.out.println("Strength: " + getStrength());
        System.out.println("Agility: " + getAgility());
        System.out.println("Energy: " + getEnergy());
    }

}
