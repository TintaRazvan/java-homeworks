
import java.io.Serializable;
public class Tree implements Serializable {
    private String species;
    private int age;
    private int branchesNumber;
    private double height;

    public Tree(String species, int age, int branchesNumber, double height) {
        this.species = species;
        this.age = age;
        this.branchesNumber = branchesNumber;
        this.height = height;
    }

    public String getSpecies() {
        return species;
    }
    public int getAge() {
        return age;
    }
    public int getBranchesNumber() {
        return branchesNumber;
    }
    public double getHeight() {
        return height;
    }

}
