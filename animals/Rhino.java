package animalReserveSystem.animals;

public class Rhino extends Animal
{
    public Rhino(String species, int age) {
        super(species, age);
    }

    @Override
    public String diet() {
        return "Rhino primarily eats fruits.";
    }
}
