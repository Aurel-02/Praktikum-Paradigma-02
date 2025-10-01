/**
 * @author Aurellia Yemima Tomy (2472001)
 */
public class Grasshoper {
    private String name;

    public Grasshoper(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void sparring(Panda panda){
        System.out.println(panda.getName() + ", get ready");
        panda.setAgility(panda.getAgility() + 9);
        panda.setEnergy(panda.getEnergy() + 5);
    }
}
