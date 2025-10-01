/**
 * @author Aurellia Yemima Tomy (2472001)
 */
public class Snake {
    private String name;
    public Snake(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void sparring(Panda panda){
        System.out.println("Ok " + panda.getName() + ". Are you ready?");
        panda.setStrength(panda.getStrength() + 8);
        panda.setEnergy(panda.getEnergy() + 6);
    }
}
