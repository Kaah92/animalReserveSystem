package animalReserveSystem.animals;

public class Zebra extends Animal
{
    public Zebra(String species, int age) {
        super(species, age);
    }

    @Override
    public String diet() {
        return "Panda primarily eats leaves.";
    }
}
