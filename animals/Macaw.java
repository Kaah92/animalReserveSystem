package animalReserveSystem.animals;

public class Macaw extends Animal
{
    private double wingSize;

    public Macaw(String species, int age, double wingSize) {
        super(species, age);
        this.wingSize = wingSize;
    }

    public String fly() {
        return "This animal flies";
    }

    public double getWingSize() {
        return wingSize;
    }

    public void setWingSize(double wingSize) {
        this.wingSize = wingSize;
    }

    @Override
    public String diet() {
        return "Macaw primarily eats seeds.";
    }

    @Override
    public String toString() {
        return "Species: " + getSpecies() + "\nAge: " + getAge() + "\nDiet: " + diet() + "\nWing size: " + getWingSize() + "\n" + fly();
    }
}
